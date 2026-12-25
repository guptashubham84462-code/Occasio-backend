package com.occasio.dto.workpay;

import com.occasio.dto.event.EventResponse;

import java.time.LocalDate;

/** Row for GET /organizer/applications. phone is set only when the application is ACCEPTED. */
public record OrganizerApplicationResponse(
        Long id,
        EventResponse event,
        String participantName,
        String skills,
        String status,
        LocalDate appliedOn,
        String phone
) {
}
