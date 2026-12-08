
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.DesignerProposalResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.DesignerProposalManagementService;

@RestController
@RequestMapping("/api/designer-proposals")
@CrossOrigin(origins = "http://localhost:5173")
public class DesignerProposalManagementController {

    private final DesignerProposalManagementService proposalService;
    private final UserRepository userRepository;

    public DesignerProposalManagementController(
            DesignerProposalManagementService proposalService,
            UserRepository userRepository) {
        this.proposalService = proposalService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{designerId}")
    public ResponseEntity<?> getDesignerProposals(
            @PathVariable Long designerId,
            Authentication authentication) {

        User loggedInUser = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found."));

        if (!loggedInUser.getRole().name().equals("DESIGNER")) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("Only designers can access designer proposals.");
        }

        if (!loggedInUser.getId().equals(designerId)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body("You cannot access another designer's proposals.");
        }

        List<DesignerProposalResponse> proposals =
                proposalService.getDesignerProposals(designerId);

        return ResponseEntity.ok(proposals);
    }
}
