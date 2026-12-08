
package com.sharvari.jwellery.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sharvari.jwellery.entity.Quotation;

public interface QuotationRepository extends JpaRepository<Quotation, Long> {

    Optional<Quotation> findByDesignRequestId(Long designRequestId);

    boolean existsByDesignRequestId(Long designRequestId);
}
