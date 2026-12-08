
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class QuotationResponse {

    private Long id;
    private Long designRequestId;
    private String customerName;
    private BigDecimal goldCost;
    private BigDecimal makingCharges;
    private BigDecimal gemstoneCost;
    private BigDecimal otherCharges;
    private BigDecimal totalAmount;
    private String adminNotes;
    private String status;
    private LocalDateTime createdAt;

    public QuotationResponse(
            Long id,
            Long designRequestId,
            String customerName,
            BigDecimal goldCost,
            BigDecimal makingCharges,
            BigDecimal gemstoneCost,
            BigDecimal otherCharges,
            BigDecimal totalAmount,
            String adminNotes,
            String status,
            LocalDateTime createdAt) {

        this.id = id;
        this.designRequestId = designRequestId;
        this.customerName = customerName;
        this.goldCost = goldCost;
        this.makingCharges = makingCharges;
        this.gemstoneCost = gemstoneCost;
        this.otherCharges = otherCharges;
        this.totalAmount = totalAmount;
        this.adminNotes = adminNotes;
        this.status = status;
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public Long getDesignRequestId() {
        return designRequestId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public BigDecimal getGoldCost() {
        return goldCost;
    }

    public BigDecimal getMakingCharges() {
        return makingCharges;
    }

    public BigDecimal getGemstoneCost() {
        return gemstoneCost;
    }

    public BigDecimal getOtherCharges() {
        return otherCharges;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public String getAdminNotes() {
        return adminNotes;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
