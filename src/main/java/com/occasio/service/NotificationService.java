package com.occasio.service;

import com.occasio.dto.notification.NotificationResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/** Module 10: persists notification intent (outbox). Failures here never roll back a committed payment or booking. */
@Service
public class NotificationService {

    public List<NotificationResponse> listForUser(Long userId) {
        throw new UnsupportedOperationException("Module 10: NotificationService.listForUser not implemented");
    }

    public NotificationResponse markRead(Long userId, Long notificationId) {
        throw new UnsupportedOperationException("Module 10: NotificationService.markRead not implemented");
    }
}
