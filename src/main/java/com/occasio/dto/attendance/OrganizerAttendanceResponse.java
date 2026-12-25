package com.occasio.dto.attendance;

import com.occasio.dto.event.EventResponse;

import java.time.Instant;

/** Row for GET /organizer/attendance. Only the organizer's own events appear. */
public record OrganizerAttendanceResponse(
        Long applicationId,
        EventResponse event,
        String participantName,
        String code,
        String status,
        Instant checkInAt,
        Instant checkOutAt
) {
}
