
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.CustomerOrderHistoryResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.CustomerOrderHistoryService;

@RestController
@RequestMapping("/api/customer-orders")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerOrderHistoryController {

    private final CustomerOrderHistoryService orderHistoryService;
    private final UserRepository userRepository;

    public CustomerOrderHistoryController(
            CustomerOrderHistoryService orderHistoryService,
            UserRepository userRepository) {
        this.orderHistoryService = orderHistoryService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<?> getOrderHistory(
            @PathVariable Long customerId,
            Authentication authentication) {

        User loggedInUser = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found."));

        String role = loggedInUser.getRole().name();

        if (role.equals("CUSTOMER") &&
                !loggedInUser.getId().equals(customerId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("You cannot access another customer's order history.");
        }

        if (!role.equals("CUSTOMER") && !role.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access denied.");
        }

        List<CustomerOrderHistoryResponse> history =
                orderHistoryService.getCustomerOrderHistory(customerId);

        return ResponseEntity.ok(history);
    }
}
