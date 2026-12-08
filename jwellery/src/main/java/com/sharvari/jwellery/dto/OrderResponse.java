
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class OrderResponse {

    private Long id;
    private String orderNumber;
    private Long quotationId;
    private String customerName;
    private BigDecimal totalAmount;
    private BigDecimal advancePaid;
    private BigDecimal remainingBalance;
    private String status;
    private LocalDateTime orderDate;

    public OrderResponse(
            Long id,
            String orderNumber,
            Long quotationId,
            String customerName,
            BigDecimal totalAmount,
            BigDecimal advancePaid,
            BigDecimal remainingBalance,
            String status,
            LocalDateTime orderDate) {

        this.id = id;
        this.orderNumber = orderNumber;
        this.quotationId = quotationId;
        this.customerName = customerName;
        this.totalAmount = totalAmount;
        this.advancePaid = advancePaid;
        this.remainingBalance = remainingBalance;
        this.status = status;
        this.orderDate = orderDate;
    }

    public Long getId() {
        return id;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public Long getQuotationId() {
        return quotationId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public BigDecimal getAdvancePaid() {
        return advancePaid;
    }

    public BigDecimal getRemainingBalance() {
        return remainingBalance;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }
}
