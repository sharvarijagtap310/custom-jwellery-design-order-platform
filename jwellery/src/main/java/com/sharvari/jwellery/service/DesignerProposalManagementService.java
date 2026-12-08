
package com.sharvari.jwellery.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sharvari.jwellery.dto.DesignerProposalResponse;
import com.sharvari.jwellery.entity.DesignProposal;
import com.sharvari.jwellery.repository.DesignProposalRepository;

@Service
public class DesignerProposalManagementService {

    private final DesignProposalRepository proposalRepository;

    public DesignerProposalManagementService(
            DesignProposalRepository proposalRepository) {
        this.proposalRepository = proposalRepository;
    }

    // Get all proposals submitted by a particular designer
    public List<DesignerProposalResponse> getDesignerProposals(
            Long designerId) {

        return proposalRepository.findAll()
                .stream()
                .filter(proposal ->
                        proposal.getDesigner().getId().equals(designerId))
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    // Convert proposal entity into response DTO
    private DesignerProposalResponse convertToResponse(
            DesignProposal proposal) {

        return new DesignerProposalResponse(
                proposal.getId(),
                proposal.getDesignRequest().getId(),
                proposal.getDesigner().getId(),
                proposal.getDesigner().getFullName(),
                proposal.getDesignRequest().getJewelleryType(),
                proposal.getDesignDescription(),
                proposal.getDesignImagePath(),
                proposal.getStatus(),
                proposal.getSubmittedAt()
        );
    }
}
