
package com.sharvari.jwellery.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.AdminPaymentResponse;
import com.sharvari.jwellery.entity.Payment;
import com.sharvari.jwellery.repository.PaymentRepository;

@Service
public class AdminPaymentService {

    private final PaymentRepository paymentRepository;

    public AdminPaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Get all customer payments
    public List<AdminPaymentResponse> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Get payments for a specific order
    public List<AdminPaymentResponse> getPaymentsByOrderId(Long orderId) {

        return paymentRepository.findByOrderId(orderId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Convert Payment entity into response DTO
    private AdminPaymentResponse convertToResponse(Payment payment) {

        return new AdminPaymentResponse(
                payment.getId(),
                payment.getOrder().getId(),
                payment.getOrder().getOrderNumber(),
                payment.getOrder().getQuotation()
                        .getDesignRequest().getCustomer().getFullName(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getTransactionReference(),
                payment.getNotes(),
                payment.getPaymentDate()
        );
    }
}
