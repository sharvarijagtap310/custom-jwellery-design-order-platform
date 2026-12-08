
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

import com.sharvari.jwellery.dto.DesignRequestRequest;
import com.sharvari.jwellery.dto.DesignRequestResponse;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.DesignRequestService;

@RestController
@RequestMapping("/api/design-requests")
@CrossOrigin(origins = "http://localhost:5173")
public class DesignRequestController {

    private final DesignRequestService designRequestService;
    private final UserRepository userRepository;

    public DesignRequestController(
            DesignRequestService designRequestService,
            UserRepository userRepository) {

        this.designRequestService = designRequestService;
        this.userRepository = userRepository;
    }

    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<?> createRequest(
            @RequestPart("request") DesignRequestRequest request,
            @RequestPart(value = "image", required = false) MultipartFile image,
            Authentication authentication) {

        User loggedInUser = getLoggedInUser(authentication);

        if (loggedInUser.getRole() != User.Role.CUSTOMER) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only customers can submit design requests");
        }

        request.setCustomerId(loggedInUser.getId());

        DesignRequestResponse response =
                designRequestService.createRequest(request, image);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<DesignRequestResponse>> getAllRequests(
            Authentication authentication) {

        User loggedInUser = getLoggedInUser(authentication);

        if (loggedInUser.getRole() != User.Role.ADMIN) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only admins can view all design requests");
        }

        return ResponseEntity.ok(designRequestService.getAllRequests());
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<?> getCustomerRequests(
            @PathVariable Long customerId,
            Authentication authentication) {

        User loggedInUser = getLoggedInUser(authentication);

        if (loggedInUser.getRole() != User.Role.ADMIN
                && !loggedInUser.getId().equals(customerId)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can only view your own design requests");
        }

        return ResponseEntity.ok(
                designRequestService.getCustomerRequests(customerId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getRequestById(
            @PathVariable Long id,
            Authentication authentication) {

        User loggedInUser = getLoggedInUser(authentication);

        DesignRequestResponse response =
                designRequestService.getRequestById(id);

        if (loggedInUser.getRole() == User.Role.ADMIN) {
            return ResponseEntity.ok(response);
        }

        if (loggedInUser.getRole() == User.Role.CUSTOMER
                && loggedInUser.getId().equals(response.getCustomerId())) {
            return ResponseEntity.ok(response);
        }

        throw new ResponseStatusException(
                HttpStatus.FORBIDDEN,
                "You are not allowed to view this design request");
    }

    private User getLoggedInUser(Authentication authentication) {
        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"));
    }
}
