package com.occasio.dto.attendance;

import com.occasio.dto.event.EventResponse;

import java.time.Instant;

/** Row for GET /participant/attendance. */
public record AttendanceResponse(
        Long applicationId,
        EventResponse event,
        String code,
        String status,
        Instant checkInAt,
        Instant checkOutAt,
        String qrImage
) {
}
