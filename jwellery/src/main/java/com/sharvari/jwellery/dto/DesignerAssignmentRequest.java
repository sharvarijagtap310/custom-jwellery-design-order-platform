
package com.sharvari.jwellery.dto;

public class DesignerAssignmentRequest {

    private Long designRequestId;
    private Long designerId;
    private String notes;

    public DesignerAssignmentRequest() {
    }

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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
