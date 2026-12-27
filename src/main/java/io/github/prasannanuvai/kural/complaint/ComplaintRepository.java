package io.github.prasannanuvai.kural.complaint;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByStudentEmailOrderByIdDesc(String email);

    @EntityGraph(attributePaths = "student")
    Page<Complaint> findAllByOrderByIdDesc(Pageable pageable);

    @EntityGraph(attributePaths = "student")
    Page<Complaint> findByStatusOrderByIdDesc(Status status, Pageable pageable);

    /** Also loads the student and the history, because the details page shows them. */
    @EntityGraph(attributePaths = { "student", "history" })
    Optional<Complaint> findWithDetailsById(Long id);

    long countByStatus(Status status);
}
