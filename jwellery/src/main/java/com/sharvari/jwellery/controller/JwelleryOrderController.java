
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.OrderRequest;
import com.sharvari.jwellery.dto.OrderResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.entity.JwelleryOrder;
import com.sharvari.jwellery.entity.Quotation;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.repository.JwelleryOrderRepository;
import com.sharvari.jwellery.repository.QuotationRepository;
import com.sharvari.jwellery.service.JwelleryOrderService;

@RestController
@RequestMapping("/api/orders")
@CrossOrigin(origins = "http://localhost:5173")
public class JwelleryOrderController {

    private final JwelleryOrderService orderService;
    private final UserRepository userRepository;
    private final QuotationRepository quotationRepository;
    private final JwelleryOrderRepository orderRepository;

    public JwelleryOrderController(
            JwelleryOrderService orderService,
            UserRepository userRepository,
            QuotationRepository quotationRepository,
            JwelleryOrderRepository orderRepository) {

        this.orderService = orderService;
        this.userRepository = userRepository;
        this.quotationRepository = quotationRepository;
        this.orderRepository = orderRepository;
    }

    @PostMapping
    public ResponseEntity<?> createOrder(
            @RequestBody OrderRequest request,
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            if (!"CUSTOMER".equals(user.getRole().name())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Only customers can create orders.");
            }

            if (request.getQuotationId() == null) {
                return ResponseEntity.badRequest()
                        .body("Quotation ID is required.");
            }

            Quotation quotation = quotationRepository
                    .findById(request.getQuotationId())
                    .orElseThrow(() ->
                            new RuntimeException("Quotation not found."));

            Long quotationCustomerId = quotation.getDesignRequest()
                    .getCustomer().getId();

            if (!quotationCustomerId.equals(user.getId())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("You cannot create an order for another customer's quotation.");
            }

            OrderResponse response = orderService.createOrder(request);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllOrders(Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            if (!"ADMIN".equals(user.getRole().name())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("Only admins can view all orders.");
            }

            List<OrderResponse> orders = orderService.getAllOrders();

            return ResponseEntity.ok(orders);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOrderById(
            @PathVariable Long id,
            Authentication authentication) {

        try {
            User user = getLoggedInUser(authentication);

            JwelleryOrder order = orderRepository.findById(id)
                    .orElseThrow(() ->
                            new RuntimeException("Order not found."));

            Long customerId = order.getQuotation()
                    .getDesignRequest().getCustomer().getId();

            if (!"ADMIN".equals(user.getRole().name())
                    && !("CUSTOMER".equals(user.getRole().name())
                    && customerId.equals(user.getId()))) {

                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("You are not allowed to view this order.");
            }

            return ResponseEntity.ok(orderService.getOrderById(id));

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
