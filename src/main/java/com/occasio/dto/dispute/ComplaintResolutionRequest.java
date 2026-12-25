package com.occasio.dto.dispute;

import com.occasio.enums.WorkerPaymentStatus;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

/** Body for POST /admin/complaints/{id}/resolve. outcome is PENDING, PAID or CANCELLED. The service checks this. */
public record ComplaintResolutionRequest(
        @NotNull WorkerPaymentStatus outcome,
        @Size(max = 1000) String note
) {
}
