package com.occasio.dto.admin;

import com.occasio.dto.event.EventResponse;

/** Row for GET /admin/complaints, with the context Admin needs to decide. */
public record AdminComplaintResponse(
        Long id,
        Long applicationId,
        EventResponse event,
        String participantName,
        String text,
        String status,
        String resolution,
        String attendanceStatus,
        String paymentReference
) {
}
