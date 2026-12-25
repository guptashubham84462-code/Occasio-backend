package com.occasio.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Body for POST /auth/resend-otp. */
public record ResendOtpRequest(
        @NotBlank @Email String email
) {
}
