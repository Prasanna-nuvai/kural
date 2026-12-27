package io.github.prasannanuvai.kural.complaint;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import io.github.prasannanuvai.kural.account.Account;
import io.github.prasannanuvai.kural.account.AccountRepository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly = true)
public class ComplaintService {

    private static final int PAGE_SIZE = 10;
    private static final int LAST_PAGE = 100_000;

    private final ComplaintRepository complaints;
    private final AccountRepository accounts;

    public ComplaintService(ComplaintRepository complaints, AccountRepository accounts) {
        this.complaints = complaints;
        this.accounts = accounts;
    }

    @Transactional
    public Long raise(String studentEmail, String title, String description, Category category) {
        Complaint complaint = new Complaint(account(studentEmail), title.trim(), description.trim(), category);
        return complaints.save(complaint).getId();
    }

    @Transactional
    public void changeStatus(Long id, Status next, String note, String staffEmail) {
        Complaint complaint = complaints.findById(id).orElseThrow(() -> new ComplaintNotFoundException(id));
        complaint.moveTo(next, note.trim(), account(staffEmail).getFullName());
    }

    public List<Complaint> findMine(String studentEmail) {
        return complaints.findByStudentEmailOrderByIdDesc(studentEmail);
    }

    /** Finds complaints for staff. A null status means "all". */
    public Page<Complaint> findForStaff(Status status, int page) {
        Pageable pageable = PageRequest.of(Math.min(Math.max(page, 0), LAST_PAGE), PAGE_SIZE);
        return status == null
                ? complaints.findAllByOrderByIdDesc(pageable)
                : complaints.findByStatusOrderByIdDesc(status, pageable);
    }

    /**
     * Staff can see every complaint. A student can see only their own; for any other
     * complaint they get "not found", so they cannot learn that it exists.
     */
    public Complaint getVisible(Long id, String viewerEmail, boolean staff) {
        return complaints.findWithDetailsById(id)
                .filter(c -> staff || c.getStudent().getEmail().equals(viewerEmail))
                .orElseThrow(() -> new ComplaintNotFoundException(id));
    }

    public Map<Status, Long> countByStatus() {
        Map<Status, Long> counts = new EnumMap<>(Status.class);
        for (Status status : Status.values()) {
            counts.put(status, complaints.countByStatus(status));
        }
        return counts;
    }

    private Account account(String email) {
        return accounts.findByEmail(email)
                .orElseThrow(() -> new IllegalStateException("The signed-in account no longer exists"));
    }
}
