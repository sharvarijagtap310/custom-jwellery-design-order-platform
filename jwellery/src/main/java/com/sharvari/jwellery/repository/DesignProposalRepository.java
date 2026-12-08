
package com.sharvari.jwellery.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sharvari.jwellery.entity.DesignProposal;

public interface DesignProposalRepository
        extends JpaRepository<DesignProposal, Long> {

    Optional<DesignProposal> findByDesignRequestId(Long designRequestId);

    boolean existsByDesignRequestId(Long designRequestId);

    List<DesignProposal> findByDesigner_Id(Long designerId);
}