package io.github.prasannanuvai.kural.complaint;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import io.github.prasannanuvai.kural.account.Account;

import jakarta.persistence.CascadeType;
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
import jakarta.persistence.OneToMany;
import jakarta.persistence.OrderBy;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

@Entity
@Table(name = "complaints")
public class Complaint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /** Stops two staff members from overwriting each other's change. */
    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "student_id", nullable = false)
    private Account student;

    @Column(nullable = false, length = 120)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Category category;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Status status;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "complaint", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("id")
    private List<StatusChange> history = new ArrayList<>();

    /** Used by JPA. */
    protected Complaint() {
    }

    public Complaint(Account student, String title, String description, Category category) {
        this.student = student;
        this.title = title;
        this.description = description;
        this.category = category;
        this.status = Status.OPEN;
        this.createdAt = LocalDateTime.now();
    }

    public void moveTo(Status next, String note, String changedBy) {
        if (!status.canMoveTo(next)) {
            throw new InvalidStatusChangeException(status, next);
        }
        status = next;
        history.add(new StatusChange(this, next, note, changedBy));
    }

    public Long getId() {
        return id;
    }

    public Account getStudent() {
        return student;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Category getCategory() {
        return category;
    }

    public Status getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<StatusChange> getHistory() {
        return Collections.unmodifiableList(history);
    }
}
