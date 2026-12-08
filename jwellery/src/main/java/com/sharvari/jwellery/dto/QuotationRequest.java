
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;

public class QuotationRequest {

    private Long designRequestId;
    private BigDecimal goldCost;
    private BigDecimal makingCharges;
    private BigDecimal gemstoneCost;
    private BigDecimal otherCharges;
    private String adminNotes;

    public Long getDesignRequestId() {
        return designRequestId;
    }

    public void setDesignRequestId(Long designRequestId) {
        this.designRequestId = designRequestId;
    }

    public BigDecimal getGoldCost() {
        return goldCost;
    }

    public void setGoldCost(BigDecimal goldCost) {
        this.goldCost = goldCost;
    }

    public BigDecimal getMakingCharges() {
        return makingCharges;
    }

    public void setMakingCharges(BigDecimal makingCharges) {
        this.makingCharges = makingCharges;
    }

    public BigDecimal getGemstoneCost() {
        return gemstoneCost;
    }

    public void setGemstoneCost(BigDecimal gemstoneCost) {
        this.gemstoneCost = gemstoneCost;
    }

    public BigDecimal getOtherCharges() {
        return otherCharges;
    }

    public void setOtherCharges(BigDecimal otherCharges) {
        this.otherCharges = otherCharges;
    }

    public String getAdminNotes() {
        return adminNotes;
    }

    public void setAdminNotes(String adminNotes) {
        this.adminNotes = adminNotes;
    }
}
