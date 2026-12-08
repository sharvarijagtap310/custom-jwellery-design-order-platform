
package com.sharvari.jwellery.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "designer_assignments")
public class DesignerAssignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "design_request_id", nullable = false, unique = true)
    private DesignRequest designRequest;

    @ManyToOne
    @JoinColumn(name = "designer_id", nullable = false)
    private User designer;

    private LocalDateTime assignedAt;

    private String status = "ASSIGNED";

    @Column(columnDefinition = "TEXT")
    private String notes;

    @PrePersist
    protected void onCreate() {
        assignedAt = LocalDateTime.now();
    }

    public DesignerAssignment() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public DesignRequest getDesignRequest() {
        return designRequest;
    }

    public void setDesignRequest(DesignRequest designRequest) {
        this.designRequest = designRequest;
    }

    public User getDesigner() {
        return designer;
    }

    public void setDesigner(User designer) {
        this.designer = designer;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}
