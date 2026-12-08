
package com.sharvari.jwellery.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.DesignerDashboardResponse;
import com.sharvari.jwellery.entity.DesignerAssignment;
import com.sharvari.jwellery.entity.DesignProposal;
import com.sharvari.jwellery.entity.User;
import com.sharvari.jwellery.repository.DesignerAssignmentRepository;
import com.sharvari.jwellery.repository.DesignProposalRepository;
import com.sharvari.jwellery.repository.UserRepository;

@Service
public class DesignerDashboardService {

    private final UserRepository userRepository;
    private final DesignerAssignmentRepository assignmentRepository;
    private final DesignProposalRepository proposalRepository;

    public DesignerDashboardService(
            UserRepository userRepository,
            DesignerAssignmentRepository assignmentRepository,
            DesignProposalRepository proposalRepository) {

        this.userRepository = userRepository;
        this.assignmentRepository = assignmentRepository;
        this.proposalRepository = proposalRepository;
    }

    public DesignerDashboardResponse getDashboard(Long designerId) {

        User designer = userRepository.findById(designerId)
                .orElseThrow(() ->
                        new RuntimeException("Designer not found"));

        if (designer.getRole() != User.Role.DESIGNER) {
            throw new RuntimeException("User is not a designer");
        }

        List<DesignerAssignment> assignments =
                assignmentRepository.findAll()
                        .stream()
                        .filter(a -> a.getDesigner().getId().equals(designerId))
                        .toList();

        List<DesignProposal> proposals =
                proposalRepository.findAll()
                        .stream()
                        .filter(p -> p.getDesigner().getId().equals(designerId))
                        .toList();

        long totalAssigned = assignments.size();
        long totalSubmitted = proposals.size();

        long pendingRequests = assignments.stream()
                .filter(a -> proposals.stream().noneMatch(
                        p -> p.getDesignRequest().getId()
                                .equals(a.getDesignRequest().getId())))
                .count();

        return new DesignerDashboardResponse(
                designer.getId(),
                designer.getFullName(),
                totalAssigned,
                totalSubmitted,
                pendingRequests
        );
    }
}
