package com.occasio.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

/** Body for PUT /participant/profile and PUT /organizer/profile. */
public record ProfileRequest(
        @NotBlank @Email @Size(max = 190) String email,
        @Pattern(regexp = "^\\+?[0-9]{10,15}$", message = "Enter a valid phone number") String phone,
        @Size(max = 100) String upiId
) {
}
