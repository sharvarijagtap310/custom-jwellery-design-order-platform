
package com.sharvari.jwellery.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.CustomerDashboardResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.CustomerDashboardService;

@RestController
@RequestMapping("/api/customer-dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class CustomerDashboardController {

    private final CustomerDashboardService dashboardService;
    private final UserRepository userRepository;

    public CustomerDashboardController(
            CustomerDashboardService dashboardService,
            UserRepository userRepository) {
        this.dashboardService = dashboardService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<?> getDashboard(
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
                    .body("You cannot access another customer's dashboard.");
        }

        if (!role.equals("CUSTOMER") && !role.equals("ADMIN")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Access denied.");
        }

        return ResponseEntity.ok(
                dashboardService.getDashboard(customerId));
    }
}
