
package com.sharvari.jwellery.dto;

import java.time.LocalDateTime;

public class ProductionTrackingResponse {

    private Long id;
    private Long orderId;
    private String orderNumber;
    private String productionStatus;
    private String remarks;
    private LocalDateTime lastUpdated;

    public ProductionTrackingResponse(
            Long id,
            Long orderId,
            String orderNumber,
            String productionStatus,
            String remarks,
            LocalDateTime lastUpdated) {

        this.id = id;
        this.orderId = orderId;
        this.orderNumber = orderNumber;
        this.productionStatus = productionStatus;
        this.remarks = remarks;
        this.lastUpdated = lastUpdated;
    }

    public Long getId() {
        return id;
    }

    public Long getOrderId() {
        return orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public String getProductionStatus() {
        return productionStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }
}
