package io.github.prasannanuvai.kural.api;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

import io.github.prasannanuvai.kural.complaint.Category;
import io.github.prasannanuvai.kural.complaint.Complaint;
import io.github.prasannanuvai.kural.complaint.ComplaintService;
import io.github.prasannanuvai.kural.complaint.Status;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/** Read-only JSON API. It uses the same login as the website. */
@RestController
@RequestMapping("/api/complaints")
public class ComplaintApiController {

    private final ComplaintService complaintService;

    public ComplaintApiController(ComplaintService complaintService) {
        this.complaintService = complaintService;
    }

    @GetMapping("/mine")
    public List<ComplaintSummary> mine(Principal principal) {
        return complaintService.findMine(principal.getName()).stream().map(ComplaintSummary::from).toList();
    }

    @GetMapping("/summary")
    public Map<Status, Long> summary() {
        return complaintService.countByStatus();
    }

    public record ComplaintSummary(Long id, String title, Category category, Status status,
            LocalDateTime createdAt) {

        static ComplaintSummary from(Complaint c) {
            return new ComplaintSummary(c.getId(), c.getTitle(), c.getCategory(), c.getStatus(), c.getCreatedAt());
        }
    }
}
