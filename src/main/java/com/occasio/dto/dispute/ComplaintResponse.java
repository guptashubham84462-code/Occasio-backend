package com.occasio.dto.dispute;

import com.occasio.dto.event.EventResponse;

/** Row for GET /participant/complaints: {id, applicationId, event, text, status, resolution}. */
public record ComplaintResponse(
        Long id,
        Long applicationId,
        EventResponse event,
        String text,
        String status,
        String resolution
) {
}
