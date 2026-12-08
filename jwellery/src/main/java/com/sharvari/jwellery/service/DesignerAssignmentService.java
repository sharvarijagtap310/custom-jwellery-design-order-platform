
package com.sharvari.jwellery.service;

import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import com.sharvari.jwellery.entity.DesignRequest;
import com.sharvari.jwellery.entity.DesignerAssignment;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.DesignRequestRepository;
import com.sharvari.jwellery.repository.DesignerAssignmentRepository;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class DesignerAssignmentService {

    private final DesignerAssignmentRepository assignmentRepository;
    private final DesignRequestRepository designRequestRepository;
    private final UserRepository userRepository;

    private static final Set<String> ALLOWED_STATUSES = Set.of(
            "ASSIGNED",
            "DESIGNING",
            "DESIGN_READY",
            "COMPLETED"
    );

    public DesignerAssignmentService(
            DesignerAssignmentRepository assignmentRepository,
            DesignRequestRepository designRequestRepository,
            UserRepository userRepository) {

        this.assignmentRepository = assignmentRepository;
        this.designRequestRepository = designRequestRepository;
        this.userRepository = userRepository;
    }

    public DesignerAssignment assignDesigner(
            Long requestId, Long designerId, String notes) {

        DesignRequest designRequest = designRequestRepository.findById(requestId)
                .orElseThrow(() -> new RuntimeException("Design request not found"));

        User designer = userRepository.findById(designerId)
                .orElseThrow(() -> new RuntimeException("Designer not found"));

        if (designer.getRole() != User.Role.DESIGNER) {
            throw new RuntimeException("Selected user is not a jewellery designer");
        }

        if (assignmentRepository.existsByDesignRequestId(requestId)) {
            throw new RuntimeException("A designer is already assigned to this request");
        }

        DesignerAssignment assignment = new DesignerAssignment();
        assignment.setDesignRequest(designRequest);
        assignment.setDesigner(designer);
        assignment.setNotes(notes);
        assignment.setStatus("ASSIGNED");

        return assignmentRepository.save(assignment);
    }

    public List<DesignerAssignment> getAllAssignments() {
        return assignmentRepository.findAll();
    }

    public DesignerAssignment getAssignmentByRequestId(Long requestId) {
        return assignmentRepository.findByDesignRequestId(requestId)
                .orElseThrow(() -> new RuntimeException(
                        "No designer assigned to this request"));
    }

    public DesignerAssignment updateProgress(
            Long assignmentId, String designerEmail, String newStatus) {

        DesignerAssignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Assignment not found"));

        if (!assignment.getDesigner().getEmail().equalsIgnoreCase(designerEmail)) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN,
                    "You can only update your own assigned work");
        }

        if (newStatus == null || !ALLOWED_STATUSES.contains(
                newStatus.trim().toUpperCase())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid progress status");
        }

        assignment.setStatus(newStatus.trim().toUpperCase());

        return assignmentRepository.save(assignment);
    }
}
