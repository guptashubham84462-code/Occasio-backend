package com.occasio.dto.workpay;

import com.occasio.dto.event.EventResponse;

import java.time.LocalDate;

/** Row for GET /participant/applications: {id, event, skills, status, appliedOn}. */
public record WorkApplicationResponse(
        Long id,
        EventResponse event,
        String skills,
        String status,
        LocalDate appliedOn
) {
}
