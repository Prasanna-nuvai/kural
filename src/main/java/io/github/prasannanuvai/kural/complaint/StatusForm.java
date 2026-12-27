package io.github.prasannanuvai.kural.complaint;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class StatusForm {

    @NotNull(message = "Choose a status")
    private Status status;

    @NotBlank(message = "Write a note for the student")
    @Size(max = 500, message = "Use 500 characters or fewer")
    private String note;

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}
