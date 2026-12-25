package com.occasio.dto.notification;

import java.time.Instant;

/** Row for GET /notifications: {id, text, read, createdAt}. */
public record NotificationResponse(
        Long id,
        String text,
        boolean read,
        Instant createdAt
) {
}
