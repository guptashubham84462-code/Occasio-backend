package com.occasio.controller;

import com.occasio.dto.notification.NotificationResponse;
import com.occasio.service.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Notifications for the signed-in user. Only the owner can read or mark their own notifications.
 * Required service methods: NotificationService.listForUser(Long), markRead(Long userId, Long notificationId).
 */
@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @GetMapping
    public ResponseEntity<List<NotificationResponse>> list(Authentication authentication) {
        return ResponseEntity.ok(notificationService.listForUser(userId(authentication)));
    }

    @PatchMapping("/{notificationId}/read")
    public ResponseEntity<NotificationResponse> markRead(Authentication authentication,
                                                         @PathVariable Long notificationId) {
        return ResponseEntity.ok(notificationService.markRead(userId(authentication), notificationId));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
