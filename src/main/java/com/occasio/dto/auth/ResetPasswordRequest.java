package com.occasio.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Body for POST /auth/reset-password. Matches the frontend field name newPassword. */
public record ResetPasswordRequest(
        @NotBlank @Email String email,
        @NotBlank @Pattern(regexp = "^[0-9]{6}$", message = "OTP must be 6 digits") String otp,
        @NotBlank @Size(min = 8, max = 72, message = "Password must be 8 to 72 characters") String newPassword
) {
}
