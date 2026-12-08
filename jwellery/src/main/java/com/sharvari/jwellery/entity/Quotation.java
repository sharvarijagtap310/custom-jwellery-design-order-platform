
package com.sharvari.jwellery.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "quotations")
public class Quotation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "design_request_id", nullable = false, unique = true)
    private DesignRequest designRequest;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal goldCost;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal makingCharges;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal gemstoneCost;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal otherCharges;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(columnDefinition = "TEXT")
    private String adminNotes;

    private String status = "PENDING";

    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }

    public Quotation() {
    }

    public Long getId() {
        return id;
    }

    public DesignRequest getDesignRequest() {
        return designRequest;
    }

    public void setDesignRequest(DesignRequest designRequest) {
        this.designRequest = designRequest;
    }

    public BigDecimal getGoldCost() {
        return goldCost;
    }

    public void setGoldCost(BigDecimal goldCost) {
        this.goldCost = goldCost;
    }

    public BigDecimal getMakingCharges() {
        return makingCharges;
    }

    public void setMakingCharges(BigDecimal makingCharges) {
        this.makingCharges = makingCharges;
    }

    public BigDecimal getGemstoneCost() {
        return gemstoneCost;
    }

    public void setGemstoneCost(BigDecimal gemstoneCost) {
        this.gemstoneCost = gemstoneCost;
    }

    public BigDecimal getOtherCharges() {
        return otherCharges;
    }

    public void setOtherCharges(BigDecimal otherCharges) {
        this.otherCharges = otherCharges;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getAdminNotes() {
        return adminNotes;
    }

    public void setAdminNotes(String adminNotes) {
        this.adminNotes = adminNotes;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
