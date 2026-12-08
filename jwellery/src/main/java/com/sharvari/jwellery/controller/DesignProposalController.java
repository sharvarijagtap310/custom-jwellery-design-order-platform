
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.DesignProposalRequest;
import com.sharvari.jwellery.dto.DesignProposalResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.DesignProposalService;

@RestController
@RequestMapping("/api/design-proposals")
@CrossOrigin(origins = "http://localhost:5173")
public class DesignProposalController {

    private final DesignProposalService proposalService;
    private final UserRepository userRepository;

    public DesignProposalController(
            DesignProposalService proposalService,
            UserRepository userRepository) {
        this.proposalService = proposalService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> submitProposal(
            @RequestBody DesignProposalRequest request,
            Authentication authentication) {
        try {
            User loggedInUser = getLoggedInDesigner(authentication);

            request.setDesignerId(loggedInUser.getId());

            DesignProposalResponse response =
                    proposalService.submitProposal(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<?> getAllProposals(
            Authentication authentication) {
        try {
            User loggedInUser = getLoggedInDesigner(authentication);

            List<DesignProposalResponse> proposals =
                    proposalService.getAllProposals(loggedInUser.getId());

            return ResponseEntity.ok(proposals);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/request/{requestId}")
    public ResponseEntity<?> getProposalByRequestId(
            @PathVariable Long requestId,
            Authentication authentication) {
        try {
            User loggedInUser = getLoggedInDesigner(authentication);

            DesignProposalResponse proposal =
                    proposalService.getProposalByRequestId(requestId);

            if (!proposal.getDesignerId().equals(loggedInUser.getId())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body("You cannot access another designer's proposal.");
            }

            return ResponseEntity.ok(proposal);

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(e.getMessage());
        }
    }

    private User getLoggedInDesigner(Authentication authentication) {

        User user = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("User not found."));

        if (!user.getRole().name().equals("DESIGNER")) {
            throw new RuntimeException(
                    "Only designers can access design proposals.");
        }

        return user;
    }
}