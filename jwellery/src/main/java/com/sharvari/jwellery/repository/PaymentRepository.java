
package com.sharvari.jwellery.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sharvari.jwellery.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    List<Payment> findByOrderId(Long orderId);

}
