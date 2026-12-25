package com.occasio.dto.admin;

import com.occasio.dto.event.EventResponse;

/** Row for GET /admin/payments. amount is in whole rupees. */
public record AdminPaymentResponse(
        Long applicationId,
        EventResponse event,
        String participantName,
        String organizerName,
        Long amount,
        String status,
        String reference
) {
}
