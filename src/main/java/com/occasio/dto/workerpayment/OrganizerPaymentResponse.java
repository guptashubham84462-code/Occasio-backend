package com.occasio.dto.workerpayment;

import com.occasio.dto.event.EventResponse;

/**
 * Row for GET /organizer/payments. payTo is shown only for this organizer's accepted applications.
 * checkedOut is true when attendance is COMPLETED, which enables the Mark paid button.
 */
public record OrganizerPaymentResponse(
        Long applicationId,
        EventResponse event,
        String participantName,
        Long amount,
        String status,
        String reference,
        String payTo,
        boolean checkedOut
) {
}
