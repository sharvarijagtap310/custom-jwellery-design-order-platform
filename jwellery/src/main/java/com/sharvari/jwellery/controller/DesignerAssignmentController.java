
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.sharvari.jwellery.dto.DesignerAssignmentRequest;
import com.sharvari.jwellery.dto.DesignerProgressUpdateRequest;
import com.sharvari.jwellery.entity.DesignerAssignment;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.UserRepository;
import com.sharvari.jwellery.service.DesignerAssignmentService;

@RestController
@RequestMapping("/api/designer-assignments")
@CrossOrigin(origins = "http://localhost:5173")
public class DesignerAssignmentController {

    private final DesignerAssignmentService assignmentService;
    private final UserRepository userRepository;

    public DesignerAssignmentController(
            DesignerAssignmentService assignmentService,
            UserRepository userRepository) {
        this.assignmentService = assignmentService;
        this.userRepository = userRepository;
    }

    @PostMapping
    public ResponseEntity<?> assignDesigner(
            @RequestBody DesignerAssignmentRequest request,
            Authentication authentication) {

        checkAdmin(authentication);

        try {
            DesignerAssignment assignment = assignmentService.assignDesigner(
                    request.getDesignRequestId(),
                    request.getDesignerId(),
                    request.getNotes()
            );

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    "Designer assigned successfully! Assignment ID: "
                            + assignment.getId()
            );

        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping
    public ResponseEntity<List<DesignerAssignment>> getAllAssignments(
            Authentication authentication) {

        checkAdmin(authentication);
        return ResponseEntity.ok(assignmentService.getAllAssignments());
    }

    @GetMapping("/request/{requestId}")
    public ResponseEntity<?> getAssignmentByRequestId(
            @PathVariable Long requestId,
            Authentication authentication) {

        checkAdmin(authentication);

        try {
            return ResponseEntity.ok(
                    assignmentService.getAssignmentByRequestId(requestId)
            );
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(e.getMessage());
        }
    }

    @PatchMapping("/{assignmentId}/progress")
    public ResponseEntity<?> updateProgress(
            @PathVariable Long assignmentId,
            @RequestBody DesignerProgressUpdateRequest request,
            Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != User.Role.DESIGNER) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only designers can update their progress"
            );
        }

        DesignerAssignment updated = assignmentService.updateProgress(
                assignmentId,
                user.getEmail(),
                request.getStatus()
        );

        return ResponseEntity.ok(updated);
    }

    private void checkAdmin(Authentication authentication) {

        User user = userRepository.findByEmail(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != User.Role.ADMIN) {
            throw new org.springframework.web.server.ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "Only admins can manage designer assignments"
            );
        }
    }
}
