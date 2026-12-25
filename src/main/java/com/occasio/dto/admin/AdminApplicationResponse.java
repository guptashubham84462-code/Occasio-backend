package com.occasio.dto.admin;

import com.occasio.dto.event.EventResponse;

import java.time.LocalDate;

/** Row for GET /admin/applications: {id, event, participantName, skills, status, appliedOn}. */
public record AdminApplicationResponse(
        Long id,
        EventResponse event,
        String participantName,
        String skills,
        String status,
        LocalDate appliedOn
) {
}
