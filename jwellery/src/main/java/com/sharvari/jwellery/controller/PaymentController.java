
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.PaymentRequest;
import com.sharvari.jwellery.dto.PaymentResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "http://localhost:5173")
public class PaymentController {

    private final PaymentService paymentService;
    private final UserRepository userRepository;
    private final JwelleryOrderRepository orderRepository;

    public PaymentController(
            PaymentService paymentService,
            UserRepository userRepository,
            JwelleryOrderRepository orderRepository) {

        this.paymentService = paymentService;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @PostMapping
    public ResponseEntity<?> recordPayment(
            @RequestBody PaymentRequest request,
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            if (request.getOrderId() == null) {
                return ResponseEntity.badRequest()
                        .body("Order ID is required.");
            }

            JwelleryOrder order = orderRepository
                    .findById(request.getOrderId())
                    .orElseThrow(() ->
                            new RuntimeException("Order not found."));

            Long customerId = order.getQuotation()
                    .getDesignRequest().getCustomer().getId();

            boolean isAdmin =
                    "ADMIN".equals(user.getRole().name());

            boolean isOwner =
                    "CUSTOMER".equals(user.getRole().name())
                    && customerId.equals(user.getId());

            if (!isAdmin && !isOwner) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("You are not allowed to record payment for this order.");
            }

            PaymentResponse response =
                    paymentService.recordPayment(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllPayments(
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            if (!"ADMIN".equals(user.getRole().name())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Only admins can view all payments.");
            }

            List<PaymentResponse> payments =
                    paymentService.getAllPayments();

            return ResponseEntity.ok(payments);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<?> getPaymentsByOrder(
            @PathVariable Long orderId,
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            JwelleryOrder order = orderRepository
                    .findById(orderId)
                    .orElseThrow(() ->
                            new RuntimeException("Order not found."));

            Long customerId = order.getQuotation()
                    .getDesignRequest().getCustomer().getId();

            boolean isAdmin =
                    "ADMIN".equals(user.getRole().name());

            boolean isOwner =
                    "CUSTOMER".equals(user.getRole().name())
                    && customerId.equals(user.getId());

            if (!isAdmin && !isOwner) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("You are not allowed to view these payments.");
            }

            return ResponseEntity.ok(
                    paymentService.getPaymentsByOrder(orderId));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    private User getLoggedInUser(Authentication authentication) {

        if (authentication == null) {
            throw new RuntimeException("Authentication required.");
        }

        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found."));
    }
}
