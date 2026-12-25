package com.occasio.notification;

import com.occasio.entity.Notification;
import com.occasio.entity.User;
import com.occasio.enums.NotificationStatus;
import com.occasio.repository.NotificationRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;
import java.util.List;

/**
 * Outbox dispatcher. enqueue() stores intent; retryFailed() sends due PENDING items.
 * Failed sends back off exponentially and become FAILED after MAX_ATTEMPTS.
 * Message bodies are never logged.
 */
@Component
public class NotificationDispatcher {

    static final int MAX_ATTEMPTS = 5;
    private static final int BATCH_SIZE = 50;
    private static final int MAX_ERROR_LENGTH = 500;

    private final NotificationRepository notificationRepository;
    private final EmailSender emailSender;
    private final Clock clock;

    public NotificationDispatcher(NotificationRepository notificationRepository,
                                  EmailSender emailSender,
                                  Clock clock) {
        this.notificationRepository = notificationRepository;
        this.emailSender = emailSender;
        this.clock = clock;
    }

    /** Store the notification in the outbox. Call inside the business transaction that caused it. */
    public Notification enqueue(User user, String subject, String htmlBody) {
        Notification n = new Notification();
        n.setUser(user);
        n.setRecipientEmail(user.getEmail());
        n.setSubject(subject);
        n.setBody(htmlBody);
        n.setStatus(NotificationStatus.PENDING);
        n.setAttempts(0);
        n.setNextAttemptAt(Instant.now(clock));
        return notificationRepository.save(n);
    }

    /** Called by NotificationRetryJob. Safe to run more than once. */
    public void retryFailed() {
        List<Long> ids = notificationRepository.findDueIds(
                NotificationStatus.PENDING, Instant.now(clock), PageRequest.of(0, BATCH_SIZE));
        for (Long id : ids) {
            deliver(id);
        }
    }

    void deliver(Long notificationId) {
        Notification n = notificationRepository.findById(notificationId).orElse(null);
        if (n == null || n.getStatus() != NotificationStatus.PENDING) return;

        try {
            emailSender.send(n.getRecipientEmail(), n.getSubject(), n.getBody());
            n.setStatus(NotificationStatus.SENT);
            n.setSentAt(Instant.now(clock));
            n.setLastError(null);
        } catch (RuntimeException ex) {
            int attempts = n.getAttempts() + 1;
            n.setAttempts(attempts);
            n.setLastError(truncate(ex.getMessage()));
            if (attempts >= MAX_ATTEMPTS) {
                n.setStatus(NotificationStatus.FAILED);
            } else {
                n.setNextAttemptAt(Instant.now(clock).plus(Duration.ofMinutes(1L << Math.min(attempts, 10))));
            }
        }
        notificationRepository.save(n);
    }

    private static String truncate(String message) {
        if (message == null) return "unknown error";
        return message.length() <= MAX_ERROR_LENGTH ? message : message.substring(0, MAX_ERROR_LENGTH);
    }
}
