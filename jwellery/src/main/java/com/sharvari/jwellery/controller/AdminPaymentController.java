
package com.sharvari.jwellery.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharvari.jwellery.dto.AdminPaymentResponse;
import com.sharvari.jwellery.service.AdminPaymentService;

@RestController
@RequestMapping("/api/admin/payments")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminPaymentController {

    private final AdminPaymentService adminPaymentService;

    public AdminPaymentController(AdminPaymentService adminPaymentService) {
        this.adminPaymentService = adminPaymentService;
    }

    // Get all customer payments
    @GetMapping
    public List<AdminPaymentResponse> getAllPayments() {
        return adminPaymentService.getAllPayments();
    }

    // Get payments for a specific order
    @GetMapping("/order/{orderId}")
    public List<AdminPaymentResponse> getPaymentsByOrderId(
            @PathVariable Long orderId) {

        return adminPaymentService.getPaymentsByOrderId(orderId);
    }
}
