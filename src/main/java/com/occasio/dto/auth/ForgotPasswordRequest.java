package com.occasio.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

/** Body for POST /auth/forgot-password. */
public record ForgotPasswordRequest(
        @NotBlank @Email String email
) {
}
