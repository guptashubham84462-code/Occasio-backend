package com.occasio.entity;

import jakarta.persistence.*;
import java.time.Instant;
import com.occasio.enums.ScanAction;
import com.occasio.enums.ScanResult;
import com.occasio.enums.ScanType;

@Entity
@Table(name = "scan_logs")
public class ScanLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Enumerated(EnumType.STRING)
    @Column(name = "scan_type", nullable = false, length = 20)
    private ScanType scanType;

    @Enumerated(EnumType.STRING)
    @Column(name = "action", nullable = false, length = 20)
    private ScanAction action;

    @Enumerated(EnumType.STRING)
    @Column(name = "result", nullable = false, length = 20)
    private ScanResult result;

    @Column(name = "reason", length = 120)
    private String reason;

    @Column(name = "scanned_by_id", nullable = false)
    private Long scannedById;

    @Column(name = "ticket_id")
    private Long ticketId;

    @Column(name = "work_pass_id")
    private Long workPassId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @PrePersist
    void onPersist() {
        if (createdAt == null) createdAt = Instant.now();
    }

    public Long getId() { return id; }

    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }

    public ScanType getScanType() { return scanType; }
    public void setScanType(ScanType scanType) { this.scanType = scanType; }

    public ScanAction getAction() { return action; }
    public void setAction(ScanAction action) { this.action = action; }

    public ScanResult getResult() { return result; }
    public void setResult(ScanResult result) { this.result = result; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }

    public Long getScannedById() { return scannedById; }
    public void setScannedById(Long scannedById) { this.scannedById = scannedById; }

    public Long getTicketId() { return ticketId; }
    public void setTicketId(Long ticketId) { this.ticketId = ticketId; }

    public Long getWorkPassId() { return workPassId; }
    public void setWorkPassId(Long workPassId) { this.workPassId = workPassId; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

}
