package com.occasio.dto.workerpayment;

import com.occasio.dto.event.EventResponse;

/** Row for GET /participant/payments. amount is in whole rupees. */
public record ParticipantPaymentResponse(
        Long applicationId,
        EventResponse event,
        Long amount,
        String status,
        String reference
) {
}
