
package com.sharvari.jwellery.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.CustomerOrderHistoryResponse;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.entity.ProductionTracking;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.ProductionTrackingRepository;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class CustomerOrderHistoryService {

    private final JwelleryOrderRepository orderRepository;
    private final ProductionTrackingRepository trackingRepository;
    private final UserRepository userRepository;

    public CustomerOrderHistoryService(
            JwelleryOrderRepository orderRepository,
            ProductionTrackingRepository trackingRepository,
            UserRepository userRepository) {

        this.orderRepository = orderRepository;
        this.trackingRepository = trackingRepository;
        this.userRepository = userRepository;
    }

    public List<CustomerOrderHistoryResponse> getCustomerOrderHistory(
            Long customerId) {

        var customer = userRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found."));

        if (customer.getRole() != com.sharvari.jwellery.entity.User.Role.CUSTOMER) {
            throw new RuntimeException("This account is not a customer.");
        }

        return orderRepository.findAll()
                .stream()
                .filter(order -> order.getQuotation()
                        .getDesignRequest()
                        .getCustomer()
                        .getId()
                        .equals(customerId))
                .map(this::convertToResponse)
                .toList();
    }

    private CustomerOrderHistoryResponse convertToResponse(
            JwelleryOrder order) {

        ProductionTracking tracking = trackingRepository
                .findByOrderId(order.getId())
                .orElse(null);

        String productionStatus = tracking != null
                ? tracking.getProductionStatus()
                : "NOT_STARTED";

        var designRequest = order.getQuotation().getDesignRequest();

        return new CustomerOrderHistoryResponse(
                order.getId(),
                order.getOrderNumber(),
                designRequest.getJewelleryType(),
                designRequest.getCategory().getName(),
                order.getTotalAmount(),
                order.getAdvancePaid(),
                order.getRemainingBalance(),
                order.getStatus(),
                productionStatus,
                order.getOrderDate()
        );
    }
}
