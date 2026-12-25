package com.occasio.dto.admin;

import com.occasio.dto.event.EventResponse;

/** Row for GET /admin/bookings: participant booking shape plus participantName. */
public record AdminBookingResponse(
        Long id,
        EventResponse event,
        String participantName,
        int quantity,
        Long total,
        String status,
        String code,
        boolean used,
        String qrImage
) {
}
