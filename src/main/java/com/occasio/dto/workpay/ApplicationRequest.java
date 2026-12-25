package com.occasio.dto.workpay;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Body for POST /participant/applications. */
public record ApplicationRequest(
        @NotNull Long eventId,
        @NotBlank @Size(max = 500) String skills
) {
}
