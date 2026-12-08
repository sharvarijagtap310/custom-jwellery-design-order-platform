
package com.sharvari.jwellery.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sharvari.jwellery.entity.DesignerAssignment;

public interface DesignerAssignmentRepository
        extends JpaRepository<DesignerAssignment, Long> {

    Optional<DesignerAssignment> findByDesignRequestId(Long designRequestId);

    boolean existsByDesignRequestId(Long designRequestId);
}

