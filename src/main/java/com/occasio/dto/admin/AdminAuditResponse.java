package com.occasio.dto.admin;

import java.time.Instant;

/** Row for GET /admin/audit-log: {time, text}, newest first. */
public record AdminAuditResponse(
        Instant time,
        String text
) {
}
