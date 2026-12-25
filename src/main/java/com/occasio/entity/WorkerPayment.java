package com.occasio.entity;

import jakarta.persistence.*;
import java.time.Instant;
import com.occasio.enums.WorkerPaymentSource;
import com.occasio.enums.WorkerPaymentStatus;

@Entity
@Table(name = "worker_payments")
public class WorkerPayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "application_id", nullable = false, unique = true)
    private WorkApplication application;

    @Column(name = "agreed_paise", nullable = false)
    private long agreedPaise;

    @Column(name = "reported_paise", nullable = false)
    private long reportedPaise;

    @Column(name = "currency", nullable = false, length = 3)
    private String currency;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private WorkerPaymentStatus status;

    @Enumerated(EnumType.STRING)
    @Column(name = "source", nullable = false, length = 30)
    private WorkerPaymentSource source;

    @Column(name = "transaction_reference", length = 80)
    private String transactionReference;

    @Column(name = "paid_at")
    private Instant paidAt;

    @Column(name = "recorded_by_id")
    private Long recordedById;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @PrePersist
    void onPersist() {
        if (createdAt == null) createdAt = Instant.now();
        updatedAt = Instant.now();
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = Instant.now();
    }

    public Long getId() { return id; }

    public WorkApplication getApplication() { return application; }
    public void setApplication(WorkApplication application) { this.application = application; }

    public long getAgreedPaise() { return agreedPaise; }
    public void setAgreedPaise(long agreedPaise) { this.agreedPaise = agreedPaise; }

    public long getReportedPaise() { return reportedPaise; }
    public void setReportedPaise(long reportedPaise) { this.reportedPaise = reportedPaise; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public WorkerPaymentStatus getStatus() { return status; }
    public void setStatus(WorkerPaymentStatus status) { this.status = status; }

    public WorkerPaymentSource getSource() { return source; }
    public void setSource(WorkerPaymentSource source) { this.source = source; }

    public String getTransactionReference() { return transactionReference; }
    public void setTransactionReference(String transactionReference) { this.transactionReference = transactionReference; }

    public Instant getPaidAt() { return paidAt; }
    public void setPaidAt(Instant paidAt) { this.paidAt = paidAt; }

    public Long getRecordedById() { return recordedById; }
    public void setRecordedById(Long recordedById) { this.recordedById = recordedById; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

}
