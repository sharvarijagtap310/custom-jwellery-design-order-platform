
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import com.sharvari.jwellery.dto.QuotationRequest;
import com.sharvari.jwellery.dto.QuotationResponse;
import com.sharvari.jwellery.entity.DesignRequest;
import com.sharvari.jwellery.entity.Quotation;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.DesignRequestRepository;
import com.sharvari.jwellery.repository.QuotationRepository;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.QuotationService;

@RestController
@RequestMapping("/api/quotations")
@CrossOrigin(origins = "http://localhost:5173")
public class QuotationController {

    private final QuotationService quotationService;
    private final UserRepository userRepository;
    private final DesignRequestRepository designRequestRepository;
    private final QuotationRepository quotationRepository;

    public QuotationController(
            QuotationService quotationService,
            UserRepository userRepository,
            DesignRequestRepository designRequestRepository,
            QuotationRepository quotationRepository) {

        this.quotationService = quotationService;
        this.userRepository = userRepository;
        this.designRequestRepository = designRequestRepository;
        this.quotationRepository = quotationRepository;
    }

    // Create quotation - ADMIN only
    @PostMapping
    public ResponseEntity<?> createQuotation(
            @RequestBody QuotationRequest request,
            Authentication authentication) {

        checkAdmin(authentication);

        try {
            QuotationResponse response =
                    quotationService.createQuotation(request);

            return ResponseEntity.status(HttpStatus.CREATED).body(response);

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Get all quotations - ADMIN only
    @GetMapping
    public ResponseEntity<List<QuotationResponse>> getAllQuotations(
            Authentication authentication) {

        checkAdmin(authentication);

        return ResponseEntity.ok(
                quotationService.getAllQuotations());
    }

    // Get quotation - ADMIN or owning CUSTOMER
    @GetMapping("/request/{requestId}")
    public ResponseEntity<?> getQuotationByRequestId(
            @PathVariable Long requestId,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        DesignRequest designRequest = designRequestRepository
                .findById(requestId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Design request not found"));

        if (user.getRole() != User.Role.ADMIN
                && !(user.getRole() == User.Role.CUSTOMER
                && designRequest.getCustomer().getId().equals(user.getId()))) {

            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot access this quotation");
        }

        try {
            return ResponseEntity.ok(
                    quotationService.getQuotationByRequestId(requestId));

        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    // Approve or reject quotation - owning CUSTOMER only
    @PutMapping("/{quotationId}/decision")
    public ResponseEntity<?> respondToQuotation(
            @PathVariable Long quotationId,
            @RequestParam String decision,
            Authentication authentication) {

        User user = getLoggedInUser(authentication);

        if (user.getRole() != User.Role.CUSTOMER) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only customers can respond to quotations");
        }

        Quotation quotation = quotationRepository.findById(quotationId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Quotation not found"));

        Long ownerId = quotation.getDesignRequest()
                .getCustomer().getId();

        if (!ownerId.equals(user.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You cannot respond to another customer's quotation");
        }

        try {
            return ResponseEntity.ok(
                    quotationService.respondToQuotation(
                            quotationId, decision));

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    // Get logged-in user
    private User getLoggedInUser(Authentication authentication) {

        return userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.UNAUTHORIZED,
                        "User not found"));
    }

    // Admin permission check
    private void checkAdmin(Authentication authentication) {

        User user = getLoggedInUser(authentication);

        if (user.getRole() != User.Role.ADMIN) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only admins can manage quotations");
        }
    }
}
