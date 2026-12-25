package com.occasio.dto.dispute;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Body for POST /participant/payments/{applicationId}/complaints. */
public record ComplaintRequest(
        @NotBlank @Size(max = 1000) String text
) {
}
