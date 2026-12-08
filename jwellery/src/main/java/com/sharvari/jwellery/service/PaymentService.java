
package com.sharvari.jwellery.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sharvari.jwellery.dto.PaymentRequest;
import com.sharvari.jwellery.dto.PaymentResponse;
import com.sharvari.jwellery.entity.Payment;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.repository.PaymentRepository;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final JwelleryOrderRepository orderRepository;

    public PaymentService(
            PaymentRepository paymentRepository,
            JwelleryOrderRepository orderRepository) {

        this.paymentRepository = paymentRepository;
        this.orderRepository = orderRepository;
    }

    @Transactional
    public PaymentResponse recordPayment(PaymentRequest request) {

        if (request.getOrderId() == null) {
            throw new RuntimeException("Order ID is required.");
        }

        if (request.getAmount() == null ||
                request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException(
                    "Payment amount must be greater than zero.");
        }

        if (request.getPaymentMethod() == null ||
                request.getPaymentMethod().isBlank()) {
            throw new RuntimeException("Payment method is required.");
        }

        JwelleryOrder order = orderRepository.findById(request.getOrderId())
                .orElseThrow(() -> new RuntimeException("Order not found."));

        if (request.getAmount().compareTo(order.getRemainingBalance()) > 0) {
            throw new RuntimeException(
                    "Payment cannot exceed the remaining balance.");
        }

        Payment payment = new Payment();

        payment.setOrder(order);
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());
        payment.setTransactionReference(request.getTransactionReference());
        payment.setNotes(request.getNotes());

        Payment savedPayment = paymentRepository.save(payment);

        BigDecimal updatedAdvance = order.getAdvancePaid()
                .add(request.getAmount());

        BigDecimal updatedBalance = order.getTotalAmount()
                .subtract(updatedAdvance);

        order.setAdvancePaid(updatedAdvance);
        order.setRemainingBalance(updatedBalance);

        if (updatedBalance.compareTo(BigDecimal.ZERO) == 0) {
            order.setStatus("PAID");
        } else {
            order.setStatus("PARTIALLY_PAID");
        }

        orderRepository.save(order);

        return convertToResponse(savedPayment);
    }

    public List<PaymentResponse> getPaymentsByOrder(Long orderId) {

        if (!orderRepository.existsById(orderId)) {
            throw new RuntimeException("Order not found.");
        }

        return paymentRepository.findByOrderId(orderId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public List<PaymentResponse> getAllPayments() {

        return paymentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private PaymentResponse convertToResponse(Payment payment) {

        return new PaymentResponse(
                payment.getId(),
                payment.getOrder().getId(),
                payment.getOrder().getOrderNumber(),
                payment.getAmount(),
                payment.getPaymentMethod(),
                payment.getTransactionReference(),
                payment.getNotes(),
                payment.getPaymentDate()
        );
    }
}
