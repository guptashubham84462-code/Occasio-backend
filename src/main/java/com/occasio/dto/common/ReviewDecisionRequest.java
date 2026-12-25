package com.occasio.dto.common;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/** Shared body {decision, note} for admin event reviews and organizer verification. Allowed values are checked in the service. */
public record ReviewDecisionRequest(
        @NotBlank @Size(max = 20) String decision,
        @Size(max = 500) String note
) {
}
