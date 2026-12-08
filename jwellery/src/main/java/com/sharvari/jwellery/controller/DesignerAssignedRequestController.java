
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.sharvari.jwellery.dto.DesignerAssignedRequestResponse;
import com.sharvari.jwellery.service.DesignerAssignedRequestService;
import com.sharvari.jwellery.repository.UserRepository;

@RestController
@RequestMapping("/api/designer-requests")
@CrossOrigin(origins = "http://localhost:5173")
public class DesignerAssignedRequestController {

    private final DesignerAssignedRequestService assignedRequestService;
    private final UserRepository userRepository;

    public DesignerAssignedRequestController(
            DesignerAssignedRequestService assignedRequestService,
            UserRepository userRepository) {
        this.assignedRequestService = assignedRequestService;
        this.userRepository = userRepository;
    }

    @GetMapping("/{designerId}")
    public List<DesignerAssignedRequestResponse> getAssignedRequests(
            @PathVariable Long designerId,
            Authentication authentication) {

        Long loggedInDesignerId = userRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"))
                .getId();

        if (!loggedInDesignerId.equals(designerId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can only view your own assigned requests");
        }

        return assignedRequestService.getAssignedRequests(designerId);
    }
}
