package com.occasio.dto.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Body for POST /auth/login and POST /auth/admin/login. */
public record LoginRequest(
        @NotBlank @Email @Size(max = 190) String email,
        @NotBlank @Size(max = 72) String password
) {
}
