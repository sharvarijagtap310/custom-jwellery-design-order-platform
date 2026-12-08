
package com.sharvari.jwellery.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.DesignerDashboardResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.DesignerDashboardService;

@RestController
@RequestMapping("/api/designer-dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DesignerDashboardController {

    private final DesignerDashboardService designerDashboardService;
    private final UserRepository userRepository;

    public DesignerDashboardController(
            DesignerDashboardService designerDashboardService,
            UserRepository userRepository) {
        this.designerDashboardService = designerDashboardService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{designerId}")
    public ResponseEntity<?> getDashboard(
            @PathVariable Long designerId,
            Authentication authentication) {

        User loggedInUser = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found."));

        String role = loggedInUser.getRole().name();

        if (!role.equals("DESIGNER")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Only designers can access designer dashboards.");
        }

        if (!loggedInUser.getId().equals(designerId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("You cannot access another designer's dashboard.");
        }

        return ResponseEntity.ok(
                designerDashboardService.getDashboard(designerId));
    }
}