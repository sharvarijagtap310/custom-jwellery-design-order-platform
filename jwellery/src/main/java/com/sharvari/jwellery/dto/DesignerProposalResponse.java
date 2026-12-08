
package com.sharvari.jwellery.dto;

import java.time.LocalDateTime;

public class DesignerProposalResponse {

    private Long proposalId;
    private Long designRequestId;
    private Long designerId;
    private String designerName;
    private String jewelleryType;
    private String designDescription;
    private String designImagePath;
    private String status;
    private LocalDateTime submittedAt;

    public DesignerProposalResponse(
            Long proposalId,
            Long designRequestId,
            Long designerId,
            String designerName,
            String jewelleryType,
            String designDescription,
            String designImagePath,
            String status,
            LocalDateTime submittedAt) {

        this.proposalId = proposalId;
        this.designRequestId = designRequestId;
        this.designerId = designerId;
        this.designerName = designerName;
        this.jewelleryType = jewelleryType;
        this.designDescription = designDescription;
        this.designImagePath = designImagePath;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public Long getProposalId() { return proposalId; }
    public Long getDesignRequestId() { return designRequestId; }
    public Long getDesignerId() { return designerId; }
    public String getDesignerName() { return designerName; }
    public String getJewelleryType() { return jewelleryType; }
    public String getDesignDescription() { return designDescription; }
    public String getDesignImagePath() { return designImagePath; }
    public String getStatus() { return status; }
    public LocalDateTime getSubmittedAt() { return submittedAt; }
}
