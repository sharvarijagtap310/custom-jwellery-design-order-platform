
package com.sharvari.jwellery.dto;

public class DesignProposalRequest {

    private Long designRequestId;
    private Long designerId;
    private String designDescription;
    private String designImagePath;

    public Long getDesignRequestId() {
        return designRequestId;
    }

    public void setDesignRequestId(Long designRequestId) {
        this.designRequestId = designRequestId;
    }

    public Long getDesignerId() {
        return designerId;
    }

    public void setDesignerId(Long designerId) {
        this.designerId = designerId;
    }

    public String getDesignDescription() {
        return designDescription;
    }

    public void setDesignDescription(String designDescription) {
        this.designDescription = designDescription;
    }

    public String getDesignImagePath() {
        return designImagePath;
    }

    public void setDesignImagePath(String designImagePath) {
        this.designImagePath = designImagePath;
    }
}
