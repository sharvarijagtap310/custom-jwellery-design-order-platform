
package com.sharvari.jwellery.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.AdminOrderResponse;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.entity.ProductionTracking;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.ProductionTrackingRepository;

@Service
public class AdminOrderService {

    private final JwelleryOrderRepository jwelleryOrderRepository;
    private final ProductionTrackingRepository productionTrackingRepository;

    public AdminOrderService(
            JwelleryOrderRepository jwelleryOrderRepository,
            ProductionTrackingRepository productionTrackingRepository) {

        this.jwelleryOrderRepository = jwelleryOrderRepository;
        this.productionTrackingRepository = productionTrackingRepository;
    }

    public List<AdminOrderResponse> getAllOrders() {

        return jwelleryOrderRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public AdminOrderResponse getOrderById(Long orderId) {

        JwelleryOrder order = jwelleryOrderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Order not found"));

        return convertToResponse(order);
    }

    private AdminOrderResponse convertToResponse(JwelleryOrder order) {

        String productionStatus = productionTrackingRepository
                .findByOrderId(order.getId())
                .map(ProductionTracking::getProductionStatus)
                .orElse("NOT_STARTED");

        return new AdminOrderResponse(
                order.getId(),
                order.getOrderNumber(),
                order.getQuotation().getDesignRequest()
                        .getCustomer().getFullName(),
                order.getQuotation().getDesignRequest()
                        .getJewelleryType(),
                order.getQuotation().getDesignRequest()
                        .getCategory().getName(),
                order.getTotalAmount(),
                order.getAdvancePaid(),
                order.getRemainingBalance(),
                order.getStatus(),
                productionStatus,
                order.getOrderDate()
        );
    }
}
