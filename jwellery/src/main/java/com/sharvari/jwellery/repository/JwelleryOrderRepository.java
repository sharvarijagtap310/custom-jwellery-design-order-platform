
package com.sharvari.jwellery.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sharvari.jwellery.entity.JwelleryOrder;

public interface JwelleryOrderRepository
        extends JpaRepository<JwelleryOrder, Long> {

    Optional<JwelleryOrder> findByQuotationId(Long quotationId);

    boolean existsByQuotationId(Long quotationId);

    Optional<JwelleryOrder> findByOrderNumber(String orderNumber);
}
