package com.occasio.dto.auth;

import com.occasio.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Body for POST /auth/register. role must be PARTICIPANT or ORGANIZER; the service rejects ADMIN. organizerName is optional. */
public record RegisterRequest(
        @NotBlank @Size(max = 120) String name,
        @NotBlank @Email @Size(max = 190) String email,
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Enter a valid phone number") String phone,
        @NotBlank @Size(min = 8, max = 72, message = "Password must be 8 to 72 characters") String password,
        @NotNull UserRole role,
        @Size(max = 150) String organizerName
) {
}
