
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.CustomerPaymentHistoryResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.CustomerPaymentHistoryService;

@RestController
@RequestMapping("/api/customer-payments")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerPaymentHistoryController {

    private final CustomerPaymentHistoryService customerPaymentHistoryService;
    private final UserRepository userRepository;

    public CustomerPaymentHistoryController(
            CustomerPaymentHistoryService customerPaymentHistoryService,
            UserRepository userRepository) {

        this.customerPaymentHistoryService = customerPaymentHistoryService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<?> getCustomerPaymentHistory(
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
                    .body("You cannot access another customer's payment history.");
        }

        if (!role.equals("CUSTOMER") && !role.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access denied.");
        }

        List<CustomerPaymentHistoryResponse> payments =
                customerPaymentHistoryService
                        .getCustomerPaymentHistory(customerId);

        return ResponseEntity.ok(payments);
    }
}