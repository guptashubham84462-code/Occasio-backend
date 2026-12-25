package com.occasio.dto.workerpayment;

import jakarta.validation.constraints.Size;

/** Body for POST /organizer/payments/{applicationId}/mark-paid. The reference is organizer-supplied evidence only. */
public record MarkPaidRequest(
        @Size(max = 100) String reference
) {
}
