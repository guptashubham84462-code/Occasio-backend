package com.occasio.notification;

/**
 * Delivery port for email. Implementations must not log message bodies.
 * A failure here must never roll back a committed payment or booking.
 */
public interface EmailSender {

    void send(String to, String subject, String htmlBody);
}
