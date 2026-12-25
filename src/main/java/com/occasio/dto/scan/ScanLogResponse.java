package com.occasio.dto.scan;

import java.time.Instant;

/** Row for GET /organizer/scan-log: {time, text}, newest first. */
public record ScanLogResponse(
        Instant time,
        String text
) {
}
