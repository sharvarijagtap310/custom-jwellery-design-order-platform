
package com.sharvari.jwellery.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.sharvari.jwellery.entity.DesignRequest;

public interface DesignRequestRepository extends JpaRepository<DesignRequest, Long> {

    List<DesignRequest> findByCustomerId(Long customerId);

    List<DesignRequest> findByStatus(String status);
}
