
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;

public class DesignRequestRequest {

    private Long customerId;
    private Long categoryId;
    private String jewelleryType;
    private String goldType;
    private String purity;
    private String size;
    private BigDecimal approximateWeight;
    private String gemstoneDetails;
    private String additionalDetails;

    public DesignRequestRequest() {
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Long categoryId) {
        this.categoryId = categoryId;
    }

    public String getJewelleryType() {
        return jewelleryType;
    }

    public void setJewelleryType(String jewelleryType) {
        this.jewelleryType = jewelleryType;
    }

    public String getGoldType() {
        return goldType;
    }

    public void setGoldType(String goldType) {
        this.goldType = goldType;
    }

    public String getPurity() {
        return purity;
    }

    public void setPurity(String purity) {
        this.purity = purity;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public BigDecimal getApproximateWeight() {
        return approximateWeight;
    }

    public void setApproximateWeight(BigDecimal approximateWeight) {
        this.approximateWeight = approximateWeight;
    }

    public String getGemstoneDetails() {
        return gemstoneDetails;
    }

    public void setGemstoneDetails(String gemstoneDetails) {
        this.gemstoneDetails = gemstoneDetails;
    }

    public String getAdditionalDetails() {
        return additionalDetails;
    }

    public void setAdditionalDetails(String additionalDetails) {
        this.additionalDetails = additionalDetails;
    }
}
