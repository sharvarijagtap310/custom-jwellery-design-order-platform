
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class AdminOrderResponse {

    private Long orderId;
    private String orderNumber;
    private String customerName;
    private String jewelleryType;
    private String categoryName;

    private BigDecimal totalAmount;
    private BigDecimal advancePaid;
    private BigDecimal remainingBalance;

    private String orderStatus;
    private String productionStatus;
    private LocalDateTime orderDate;

    public AdminOrderResponse(
            Long orderId,
            String orderNumber,
            String customerName,
            String jewelleryType,
            String categoryName,
            BigDecimal totalAmount,
            BigDecimal advancePaid,
            BigDecimal remainingBalance,
            String orderStatus,
            String productionStatus,
            LocalDateTime orderDate) {

        this.orderId = orderId;
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.jewelleryType = jewelleryType;
        this.categoryName = categoryName;
        this.totalAmount = totalAmount;
        this.advancePaid = advancePaid;
        this.remainingBalance = remainingBalance;
        this.orderStatus = orderStatus;
        this.productionStatus = productionStatus;
        this.orderDate = orderDate;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getJewelleryType() {
        return jewelleryType;
    }

    public String getCategoryName() {
        return categoryName;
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

    public String getOrderStatus() {
        return orderStatus;
    }

    public String getProductionStatus() {
        return productionStatus;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }
}
