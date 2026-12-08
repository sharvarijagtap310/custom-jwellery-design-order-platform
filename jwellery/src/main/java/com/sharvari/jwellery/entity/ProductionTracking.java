
package com.sharvari.jwellery.entity;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "production_tracking")
public class ProductionTracking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private JwelleryOrder order;

    @Column(nullable = false)
    private String productionStatus = "CONFIRMED";

    private String remarks;

    private LocalDateTime lastUpdated;

    @PrePersist
    @PreUpdate
    protected void updateTimestamp() {
        lastUpdated = LocalDateTime.now();
    }

    public ProductionTracking() {
    }

    public Long getId() {
        return id;
    }

    public JwelleryOrder getOrder() {
        return order;
    }

    public void setOrder(JwelleryOrder order) {
        this.order = order;
    }

    public String getProductionStatus() {
        return productionStatus;
    }

    public void setProductionStatus(String productionStatus) {
        this.productionStatus = productionStatus;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public LocalDateTime getLastUpdated() {
        return lastUpdated;
    }
}
