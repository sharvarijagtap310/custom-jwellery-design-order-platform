
package com.sharvari.jwellery.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.DesignerAssignedRequestResponse;
import com.sharvari.jwellery.entity.DesignerAssignment;
import com.sharvari.jwellery.repository.DesignerAssignmentRepository;

@Service
public class DesignerAssignedRequestService {

    private final DesignerAssignmentRepository assignmentRepository;

    public DesignerAssignedRequestService(
            DesignerAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    // Get all requests assigned to a particular designer
    public List<DesignerAssignedRequestResponse> getAssignedRequests(
            Long designerId) {

        return assignmentRepository.findAll()
                .stream()
                .filter(assignment ->
                        assignment.getDesigner().getId().equals(designerId))
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Convert assignment entity into response DTO
    private DesignerAssignedRequestResponse convertToResponse(
            DesignerAssignment assignment) {

        return new DesignerAssignedRequestResponse(
                assignment.getId(),
                assignment.getDesignRequest().getId(),
                assignment.getDesigner().getId(),
                assignment.getDesigner().getFullName(),
                assignment.getDesignRequest().getCustomer().getFullName(),
                assignment.getDesignRequest().getCategory().getName(),
                assignment.getDesignRequest().getJewelleryType(),
                assignment.getDesignRequest().getGoldType(),
                assignment.getDesignRequest().getPurity(),
                assignment.getDesignRequest().getSize(),
                assignment.getDesignRequest().getApproximateWeight(),
                assignment.getDesignRequest().getGemstoneDetails(),
                assignment.getDesignRequest().getAdditionalDetails(),
                assignment.getStatus(),
                assignment.getNotes(),
                assignment.getAssignedAt()
        );
    }
}
