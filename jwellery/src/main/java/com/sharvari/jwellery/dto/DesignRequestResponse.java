
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DesignRequestResponse {

    private Long id;
    private Long customerId;
    private String customerName;
    private Long categoryId;
    private String categoryName;
    private String jewelleryType;
    private String goldType;
    private String purity;
    private String size;
    private BigDecimal approximateWeight;
    private String gemstoneDetails;
    private String additionalDetails;
    private String referenceImagePath;
    private String status;
    private String designerProgress;
    private LocalDateTime createdAt;

    public DesignRequestResponse() {
    }

    public DesignRequestResponse(
            Long id,
            Long customerId,
            String customerName,
            Long categoryId,
            String categoryName,
            String jewelleryType,
            String goldType,
            String purity,
            String size,
            BigDecimal approximateWeight,
            String gemstoneDetails,
            String additionalDetails,
            String referenceImagePath,
            String status,
            LocalDateTime createdAt) {

        this.id = id;
        this.customerId = customerId;
        this.customerName = customerName;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.jewelleryType = jewelleryType;
        this.goldType = goldType;
        this.purity = purity;
        this.size = size;
        this.approximateWeight = approximateWeight;
        this.gemstoneDetails = gemstoneDetails;
        this.additionalDetails = additionalDetails;
        this.referenceImagePath = referenceImagePath;
        this.status = status;
        this.createdAt = createdAt;
        this.designerProgress = "NOT_ASSIGNED";
    }

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Long getCategoryId() {
        return categoryId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public String getJewelleryType() {
        return jewelleryType;
    }

    public String getGoldType() {
        return goldType;
    }

    public String getPurity() {
        return purity;
    }

    public String getSize() {
        return size;
    }

    public BigDecimal getApproximateWeight() {
        return approximateWeight;
    }

    public String getGemstoneDetails() {
        return gemstoneDetails;
    }

    public String getAdditionalDetails() {
        return additionalDetails;
    }

    public String getReferenceImagePath() {
        return referenceImagePath;
    }

    public String getStatus() {
        return status;
    }

    public String getDesignerProgress() {
        return designerProgress;
    }

    public void setDesignerProgress(String designerProgress) {
        this.designerProgress = designerProgress;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}