package io.github.prasannanuvai.kural.complaint;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class ComplaintForm {

    @NotBlank(message = "Enter a short title")
    @Size(max = 120, message = "Use 120 characters or fewer")
    private String title;

    @NotNull(message = "Choose a category")
    private Category category;

    @NotBlank(message = "Describe the problem")
    @Size(max = 2000, message = "Use 2000 characters or fewer")
    private String description;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
