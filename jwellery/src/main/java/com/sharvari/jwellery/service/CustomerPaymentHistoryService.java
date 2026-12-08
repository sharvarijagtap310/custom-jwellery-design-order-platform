
package com.sharvari.jwellery.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.CustomerPaymentHistoryResponse;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.entity.Payment;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.PaymentRepository;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class CustomerPaymentHistoryService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;

    public CustomerPaymentHistoryService(
            PaymentRepository paymentRepository,
            UserRepository userRepository) {

        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
    }

    public List<CustomerPaymentHistoryResponse> getCustomerPaymentHistory(
            Long customerId) {

        User customer = userRepository.findById(customerId)
                .orElseThrow(() ->
                        new RuntimeException("Customer not found"));

        if (customer.getRole() != User.Role.CUSTOMER) {
            throw new RuntimeException("This account is not a customer");
        }

        List<Payment> payments = paymentRepository.findAll();

        List<CustomerPaymentHistoryResponse> history = new ArrayList<>();

        for (Payment payment : payments) {

            JwelleryOrder order = payment.getOrder();

            Long orderCustomerId = order.getQuotation()
                    .getDesignRequest()
                    .getCustomer()
                    .getId();

            if (orderCustomerId.equals(customerId)) {

                CustomerPaymentHistoryResponse response =
                        new CustomerPaymentHistoryResponse(
                                payment.getId(),
                                order.getId(),
                                order.getOrderNumber(),
                                payment.getAmount(),
                                payment.getPaymentMethod(),
                                payment.getTransactionReference(),
                                payment.getNotes(),
                                payment.getPaymentDate()
                        );

                history.add(response);
            }
        }

        return history;
    }
}
