package io.github.prasannanuvai.kural.complaint;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

/** One line in the history of a complaint. */
@Entity
@Table(name = "status_changes")
public class StatusChange {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "complaint_id", nullable = false)
    private Complaint complaint;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Status status;

    @Column(nullable = false, length = 500)
    private String note;

    @Column(nullable = false, length = 80)
    private String changedBy;

    @Column(nullable = false)
    private LocalDateTime changedAt;

    /** Used by JPA. */
    protected StatusChange() {
    }

    StatusChange(Complaint complaint, Status status, String note, String changedBy) {
        this.complaint = complaint;
        this.status = status;
        this.note = note;
        this.changedBy = changedBy;
        this.changedAt = LocalDateTime.now();
    }

    public Status getStatus() {
        return status;
    }

    public String getNote() {
        return note;
    }

    public String getChangedBy() {
        return changedBy;
    }

    public LocalDateTime getChangedAt() {
        return changedAt;
    }
}
