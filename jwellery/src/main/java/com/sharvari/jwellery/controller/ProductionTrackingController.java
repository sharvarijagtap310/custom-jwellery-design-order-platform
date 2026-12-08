
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.ProductionTrackingRequest;
import com.sharvari.jwellery.dto.ProductionTrackingResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.service.ProductionTrackingService;

@RestController
@RequestMapping("/api/production-tracking")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductionTrackingController {

    private final ProductionTrackingService trackingService;
    private final UserRepository userRepository;
    private final JwelleryOrderRepository orderRepository;

    public ProductionTrackingController(
            ProductionTrackingService trackingService,
            UserRepository userRepository,
            JwelleryOrderRepository orderRepository) {

        this.trackingService = trackingService;
        this.userRepository = userRepository;
        this.orderRepository = orderRepository;
    }

    @PostMapping
    public ResponseEntity<?> updateStatus(
            @RequestBody ProductionTrackingRequest request,
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            if (!"ADMIN".equals(user.getRole().name())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Only admins can update production status.");
            }

            ProductionTrackingResponse response =
                    trackingService.updateProductionStatus(request);

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllTracking(
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            if (!"ADMIN".equals(user.getRole().name())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Only admins can view all production records.");
            }

            List<ProductionTrackingResponse> tracking =
                    trackingService.getAllTracking();

            return ResponseEntity.ok(tracking);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest()
                    .body(e.getMessage());
        }
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<?> getByOrderId(
            @PathVariable Long orderId,
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            JwelleryOrder order = orderRepository.findById(orderId)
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
                        .body("You are not allowed to view this production status.");
            }

            return ResponseEntity.ok(
                    trackingService.getTrackingByOrderId(orderId));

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

