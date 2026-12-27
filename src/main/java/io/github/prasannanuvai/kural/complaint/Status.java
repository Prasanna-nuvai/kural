package io.github.prasannanuvai.kural.complaint;

import java.util.Arrays;
import java.util.List;

public enum Status {

    OPEN("Open"),
    IN_PROGRESS("In progress"),
    RESOLVED("Resolved"),
    REJECTED("Rejected");

    private final String label;

    Status(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    /** The rules of the workflow. A resolved complaint can be reopened; a rejected one is final. */
    public boolean canMoveTo(Status next) {
        return switch (this) {
            case OPEN -> next == IN_PROGRESS || next == REJECTED;
            case IN_PROGRESS -> next == RESOLVED || next == REJECTED;
            case RESOLVED -> next == IN_PROGRESS;
            case REJECTED -> false;
        };
    }

    public List<Status> getNextOptions() {
        return Arrays.stream(values()).filter(this::canMoveTo).toList();
    }
}
