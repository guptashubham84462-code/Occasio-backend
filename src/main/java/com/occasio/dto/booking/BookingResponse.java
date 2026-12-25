package com.occasio.dto.booking;

import com.occasio.dto.event.EventResponse;

/** Row for GET /participant/bookings. total is in whole rupees. code and qrImage are shown only to the booking owner. */
public record BookingResponse(
        Long id,
        EventResponse event,
        int quantity,
        Long total,
        String status,
        String code,
        boolean used,
        String qrImage
) {
}
