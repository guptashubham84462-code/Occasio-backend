package com.occasio.dto.workpay;

import com.occasio.enums.ApplicationStatus;
import jakarta.validation.constraints.NotNull;

/** Body for POST /organizer/applications/{id}/decision. Only ACCEPTED or REJECTED are allowed; the service checks this. */
public record ApplicationDecisionRequest(
        @NotNull ApplicationStatus decision
) {
}
