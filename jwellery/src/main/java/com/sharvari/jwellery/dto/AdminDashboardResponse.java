
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;

public class AdminDashboardResponse {

    private long totalCustomers;
    private long totalDesignRequests;
    private long totalOrders;
    private long totalPayments;

    private BigDecimal totalRevenue;
    private BigDecimal totalAdvanceCollected;
    private BigDecimal totalPendingBalance;

    public AdminDashboardResponse(
            long totalCustomers,
            long totalDesignRequests,
            long totalOrders,
            long totalPayments,
            BigDecimal totalRevenue,
            BigDecimal totalAdvanceCollected,
            BigDecimal totalPendingBalance) {

        this.totalCustomers = totalCustomers;
        this.totalDesignRequests = totalDesignRequests;
        this.totalOrders = totalOrders;
        this.totalPayments = totalPayments;
        this.totalRevenue = totalRevenue;
        this.totalAdvanceCollected = totalAdvanceCollected;
        this.totalPendingBalance = totalPendingBalance;
    }

    public long getTotalCustomers() {
        return totalCustomers;
    }

    public long getTotalDesignRequests() {
        return totalDesignRequests;
    }

    public long getTotalOrders() {
        return totalOrders;
    }

    public long getTotalPayments() {
        return totalPayments;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }

    public BigDecimal getTotalAdvanceCollected() {
        return totalAdvanceCollected;
    }

    public BigDecimal getTotalPendingBalance() {
        return totalPendingBalance;
    }
}
