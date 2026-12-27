package io.github.prasannanuvai.kural.account;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegistrationForm {

    @NotBlank(message = "Enter your name")
    @Size(max = 80, message = "Use 80 characters or fewer")
    private String fullName;

    @NotBlank(message = "Enter your email")
    @Email(message = "Enter a valid email")
    @Size(max = 120, message = "Use 120 characters or fewer")
    private String email;

    // BCrypt reads at most 72 bytes, so the length and the character set are limited.
    @NotBlank(message = "Enter a password")
    @Size(min = 8, max = 64, message = "Use 8 to 64 characters")
    @Pattern(regexp = "\\p{ASCII}*", message = "Use English letters, numbers and symbols only")
    private String password;

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
