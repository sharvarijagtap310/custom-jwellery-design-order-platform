
package com.sharvari.jwellery.dto;

public class DesignerDashboardResponse {

    private Long designerId;
    private String designerName;
    private long totalAssignedRequests;
    private long totalProposalsSubmitted;
    private long pendingRequests;

    public DesignerDashboardResponse(
            Long designerId,
            String designerName,
            long totalAssignedRequests,
            long totalProposalsSubmitted,
            long pendingRequests) {

        this.designerId = designerId;
        this.designerName = designerName;
        this.totalAssignedRequests = totalAssignedRequests;
        this.totalProposalsSubmitted = totalProposalsSubmitted;
        this.pendingRequests = pendingRequests;
    }

    public Long getDesignerId() {
        return designerId;
    }

    public String getDesignerName() {
        return designerName;
    }

    public long getTotalAssignedRequests() {
        return totalAssignedRequests;
    }

    public long getTotalProposalsSubmitted() {
        return totalProposalsSubmitted;
    }

    public long getPendingRequests() {
        return pendingRequests;
    }
}
