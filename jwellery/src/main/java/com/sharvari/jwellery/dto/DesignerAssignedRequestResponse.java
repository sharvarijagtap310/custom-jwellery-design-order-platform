
package com.sharvari.jwellery.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class DesignerAssignedRequestResponse {

    private Long assignmentId;
    private Long designRequestId;
    private Long designerId;
    private String designerName;
    private String customerName;
    private String categoryName;
    private String jewelleryType;
    private String goldType;
    private String purity;
    private String size;
    private BigDecimal approximateWeight;
    private String gemstoneDetails;
    private String additionalDetails;
    private String assignmentStatus;
    private String assignmentNotes;
    private LocalDateTime assignedAt;

    public DesignerAssignedRequestResponse(
            Long assignmentId,
            Long designRequestId,
            Long designerId,
            String designerName,
            String customerName,
            String categoryName,
            String jewelleryType,
            String goldType,
            String purity,
            String size,
            BigDecimal approximateWeight,
            String gemstoneDetails,
            String additionalDetails,
            String assignmentStatus,
            String assignmentNotes,
            LocalDateTime assignedAt) {

        this.assignmentId = assignmentId;
        this.designRequestId = designRequestId;
        this.designerId = designerId;
        this.designerName = designerName;
        this.customerName = customerName;
        this.categoryName = categoryName;
        this.jewelleryType = jewelleryType;
        this.goldType = goldType;
        this.purity = purity;
        this.size = size;
        this.approximateWeight = approximateWeight;
        this.gemstoneDetails = gemstoneDetails;
        this.additionalDetails = additionalDetails;
        this.assignmentStatus = assignmentStatus;
        this.assignmentNotes = assignmentNotes;
        this.assignedAt = assignedAt;
    }

    public Long getAssignmentId() { return assignmentId; }
    public Long getDesignRequestId() { return designRequestId; }
    public Long getDesignerId() { return designerId; }
    public String getDesignerName() { return designerName; }
    public String getCustomerName() { return customerName; }
    public String getCategoryName() { return categoryName; }
    public String getJewelleryType() { return jewelleryType; }
    public String getGoldType() { return goldType; }
    public String getPurity() { return purity; }
    public String getSize() { return size; }
    public BigDecimal getApproximateWeight() { return approximateWeight; }
    public String getGemstoneDetails() { return gemstoneDetails; }
    public String getAdditionalDetails() { return additionalDetails; }
    public String getAssignmentStatus() { return assignmentStatus; }
    public String getAssignmentNotes() { return assignmentNotes; }
    public LocalDateTime getAssignedAt() { return assignedAt; }
}
