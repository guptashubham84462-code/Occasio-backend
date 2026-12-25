package com.occasio.dto.ticket;

/** One admission entitlement, if the frontend later shows tickets one by one. */
public record TicketResponse(
        Long id,
        String status,
        String qrImage
) {
}
