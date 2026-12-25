package com.occasio.scheduler;

import com.occasio.notification.NotificationDispatcher;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Retries FAILED notifications from the outbox. A failed send never rolls back a committed payment or booking.
 * Needs NotificationDispatcher.retryFailed() (Module 10).
 */
@Component
public class NotificationRetryJob {

    private final NotificationDispatcher notificationDispatcher;

    public NotificationRetryJob(NotificationDispatcher notificationDispatcher) {
        this.notificationDispatcher = notificationDispatcher;
    }

    @Scheduled(fixedDelayString = "${occasio.jobs.notification-retry-ms:120000}")
    public void run() {
        notificationDispatcher.retryFailed();
    }
}
