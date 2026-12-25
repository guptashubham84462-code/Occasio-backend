package com.occasio.dto.organizer;

/** Row for GET /admin/organizers: {id, name, contact, status, note}. */
public record AdminOrganizerResponse(
        Long id,
        String name,
        String contact,
        String status,
        String note
) {
}
