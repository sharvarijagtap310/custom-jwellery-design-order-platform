
package com.sharvari.jwellery.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.DesignProposalRequest;
import com.sharvari.jwellery.dto.DesignProposalResponse;
import com.sharvari.jwellery.entity.DesignProposal;
import com.sharvari.jwellery.entity.DesignerAssignment;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.DesignProposalRepository;
import com.sharvari.jwellery.repository.DesignerAssignmentRepository;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class DesignProposalService {

    private final DesignProposalRepository proposalRepository;
    private final DesignerAssignmentRepository assignmentRepository;
    private final UserRepository userRepository;

    public DesignProposalService(
            DesignProposalRepository proposalRepository,
            DesignerAssignmentRepository assignmentRepository,
            UserRepository userRepository) {

        this.proposalRepository = proposalRepository;
        this.assignmentRepository = assignmentRepository;
        this.userRepository = userRepository;
    }

    public DesignProposalResponse submitProposal(
            DesignProposalRequest request) {

        if (request.getDesignRequestId() == null
                || request.getDesignerId() == null) {
            throw new RuntimeException(
                    "Request ID and Designer ID are required.");
        }

        if (request.getDesignDescription() == null
                || request.getDesignDescription().isBlank()) {
            throw new RuntimeException(
                    "Design description is required.");
        }

        DesignerAssignment assignment = assignmentRepository
                .findByDesignRequestId(request.getDesignRequestId())
                .orElseThrow(() -> new RuntimeException(
                        "No designer assignment found for this request."));

        User designer = userRepository.findById(request.getDesignerId())
                .orElseThrow(() ->
                        new RuntimeException("Designer not found."));

        if (!"DESIGNER".equals(designer.getRole().name())) {
            throw new RuntimeException(
                    "Selected user is not a designer.");
        }

        if (!assignment.getDesigner().getId().equals(designer.getId())) {
            throw new RuntimeException(
                    "You are not assigned to this design request.");
        }

        if (proposalRepository.existsByDesignRequestId(
                request.getDesignRequestId())) {
            throw new RuntimeException(
                    "A proposal has already been submitted for this request.");
        }

        DesignProposal proposal = new DesignProposal();
        proposal.setDesignRequest(assignment.getDesignRequest());
        proposal.setDesigner(designer);
        proposal.setDesignDescription(
                request.getDesignDescription().trim());
        proposal.setDesignImagePath(request.getDesignImagePath());
        proposal.setStatus("SUBMITTED");

        DesignProposal saved = proposalRepository.save(proposal);

        return convertToResponse(saved);
    }

    // Get proposals belonging to a specific designer
    public List<DesignProposalResponse> getAllProposals(Long designerId) {

        return proposalRepository.findByDesigner_Id(designerId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public DesignProposalResponse getProposalByRequestId(Long requestId) {

        DesignProposal proposal = proposalRepository
                .findByDesignRequestId(requestId)
                .orElseThrow(() -> new RuntimeException(
                        "Proposal not found for this request."));

        return convertToResponse(proposal);
    }

    private DesignProposalResponse convertToResponse(
            DesignProposal proposal) {

        return new DesignProposalResponse(
                proposal.getId(),
                proposal.getDesignRequest().getId(),
                proposal.getDesigner().getId(),
                proposal.getDesigner().getFullName(),
                proposal.getDesignDescription(),
                proposal.getDesignImagePath(),
                proposal.getStatus(),
                proposal.getSubmittedAt()
        );
    }
}