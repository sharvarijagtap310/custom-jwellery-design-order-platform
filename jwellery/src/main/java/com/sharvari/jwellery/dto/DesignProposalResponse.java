
package com.sharvari.jwellery.dto;

import java.time.LocalDateTime;

public class DesignProposalResponse {

    private Long id;
    private Long designRequestId;
    private Long designerId;
    private String designerName;
    private String designDescription;
    private String designImagePath;
    private String status;
    private LocalDateTime submittedAt;

    public DesignProposalResponse(
            Long id,
            Long designRequestId,
            Long designerId,
            String designerName,
            String designDescription,
            String designImagePath,
            String status,
            LocalDateTime submittedAt) {

        this.id = id;
        this.designRequestId = designRequestId;
        this.designerId = designerId;
        this.designerName = designerName;
        this.designDescription = designDescription;
        this.designImagePath = designImagePath;
        this.status = status;
        this.submittedAt = submittedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getDesignRequestId() {
        return designRequestId;
    }

    public Long getDesignerId() {
        return designerId;
    }

    public String getDesignerName() {
        return designerName;
    }

    public String getDesignDescription() {
        return designDescription;
    }

    public String getDesignImagePath() {
        return designImagePath;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
}
