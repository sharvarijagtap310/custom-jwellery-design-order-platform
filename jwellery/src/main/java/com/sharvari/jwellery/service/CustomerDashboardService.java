
package com.sharvari.jwellery.service;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.CustomerDashboardResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.repository.DesignRequestRepository;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.PaymentRepository;

@Service
public class CustomerDashboardService {

    private final UserRepository userRepository;
    private final DesignRequestRepository designRequestRepository;
    private final JwelleryOrderRepository orderRepository;
    private final PaymentRepository paymentRepository;

    public CustomerDashboardService(
            UserRepository userRepository,
            DesignRequestRepository designRequestRepository,
            JwelleryOrderRepository orderRepository,
            PaymentRepository paymentRepository) {

        this.userRepository = userRepository;
        this.designRequestRepository = designRequestRepository;
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
    }

    public CustomerDashboardResponse getDashboard(Long customerId) {

        User customer = userRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found."));

        if (customer.getRole() != User.Role.CUSTOMER) {
            throw new RuntimeException("This account is not a customer.");
        }

        int totalRequests = designRequestRepository
                .findByCustomerId(customerId).size();

        int totalOrders = (int) orderRepository.findAll()
                .stream()
                .filter(order -> order.getQuotation()
                        .getDesignRequest()
                        .getCustomer()
                        .getId()
                        .equals(customerId))
                .count();

        int totalPayments = (int) paymentRepository.findAll()
                .stream()
                .filter(payment -> payment.getOrder()
                        .getQuotation()
                        .getDesignRequest()
                        .getCustomer()
                        .getId()
                        .equals(customerId))
                .count();

        return new CustomerDashboardResponse(
                customer.getId(),
                customer.getFullName(),
                customer.getEmail(),
                totalRequests,
                totalOrders,
                totalPayments
        );
    }
}