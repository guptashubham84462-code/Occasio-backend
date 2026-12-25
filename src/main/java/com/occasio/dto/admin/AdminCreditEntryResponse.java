package com.occasio.dto.admin;

import java.time.LocalDate;

/** Row for GET /admin/credits: {organizerName, date, description, change}. */
public record AdminCreditEntryResponse(
        String organizerName,
        LocalDate date,
        String description,
        int change
) {
}
