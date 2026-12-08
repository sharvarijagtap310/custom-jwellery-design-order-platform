
package com.sharvari.jwellery.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sharvari.jwellery.dto.AdminDashboardResponse;
import com.sharvari.jwellery.service.AdminDashboardService;

@RestController
@RequestMapping("/api/admin-dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class AdminDashboardController {

    private final AdminDashboardService adminDashboardService;

    public AdminDashboardController(
            AdminDashboardService adminDashboardService) {

        this.adminDashboardService = adminDashboardService;
    }

    @GetMapping
    public AdminDashboardResponse getDashboardStatistics() {

        return adminDashboardService.getDashboardStatistics();
    }
}
