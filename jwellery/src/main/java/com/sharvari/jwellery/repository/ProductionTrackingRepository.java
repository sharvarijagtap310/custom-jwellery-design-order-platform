
package com.sharvari.jwellery.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sharvari.jwellery.entity.ProductionTracking;

public interface ProductionTrackingRepository
        extends JpaRepository<ProductionTracking, Long> {

    Optional<ProductionTracking> findByOrderId(Long orderId);

    boolean existsByOrderId(Long orderId);
}
