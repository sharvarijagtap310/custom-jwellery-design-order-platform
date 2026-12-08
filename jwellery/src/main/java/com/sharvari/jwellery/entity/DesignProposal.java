
package com.sharvari.jwellery.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;

@Entity
@Table(name = "design_proposals")
public class DesignProposal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "design_request_id", nullable = false)
    private DesignRequest designRequest;

    @ManyToOne
    @JoinColumn(name = "designer_id", nullable = false)
    private User designer;

    @Column(columnDefinition = "TEXT")
    private String designDescription;

    private String designImagePath;

    private String status = "SUBMITTED";

    private LocalDateTime submittedAt;

    @PrePersist
    protected void onCreate() {
        submittedAt = LocalDateTime.now();
    }

    public DesignProposal() {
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getSubmittedAt() {
        return submittedAt;
    }
}
