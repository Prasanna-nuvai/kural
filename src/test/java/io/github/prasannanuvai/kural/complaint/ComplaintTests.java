package io.github.prasannanuvai.kural.complaint;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import io.github.prasannanuvai.kural.account.Account;
import io.github.prasannanuvai.kural.account.Role;

import org.junit.jupiter.api.Test;

class ComplaintTests {

    private final Account student = new Account("Test Student", "student@example.com", "hash", Role.STUDENT);
    private final Complaint complaint = new Complaint(student, "Broken fan", "Room 12", Category.CLASSROOM);

    @Test
    void startsOpenWithNoHistory() {
        assertThat(complaint.getStatus()).isEqualTo(Status.OPEN);
        assertThat(complaint.getHistory()).isEmpty();
    }

    @Test
    void recordsEachStatusChange() {
        complaint.moveTo(Status.IN_PROGRESS, "Electrician called", "Staff");
        complaint.moveTo(Status.RESOLVED, "Fan replaced", "Staff");

        assertThat(complaint.getStatus()).isEqualTo(Status.RESOLVED);
        assertThat(complaint.getHistory()).extracting(StatusChange::getStatus)
                .containsExactly(Status.IN_PROGRESS, Status.RESOLVED);
    }

    @Test
    void cannotSkipFromOpenToResolved() {
        assertThatThrownBy(() -> complaint.moveTo(Status.RESOLVED, "Done", "Staff"))
                .isInstanceOf(InvalidStatusChangeException.class);
        assertThat(complaint.getStatus()).isEqualTo(Status.OPEN);
        assertThat(complaint.getHistory()).isEmpty();
    }

    @Test
    void rejectedIsFinal() {
        complaint.moveTo(Status.REJECTED, "Duplicate", "Staff");

        assertThat(complaint.getStatus().getNextOptions()).isEmpty();
    }
}
