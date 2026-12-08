
package com.sharvari.jwellery.dto;

public class CustomerDashboardResponse {

    private Long customerId;
    private String customerName;
    private String email;

    private int totalDesignRequests;
    private int totalOrders;
    private int totalPayments;

    public CustomerDashboardResponse(
            Long customerId,
            String customerName,
            String email,
            int totalDesignRequests,
            int totalOrders,
            int totalPayments) {

        this.customerId = customerId;
        this.customerName = customerName;
        this.email = email;
        this.totalDesignRequests = totalDesignRequests;
        this.totalOrders = totalOrders;
        this.totalPayments = totalPayments;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public int getTotalDesignRequests() {
        return totalDesignRequests;
    }

    public int getTotalOrders() {
        return totalOrders;
    }

    public int getTotalPayments() {
        return totalPayments;
    }
}
