package com.occasio.controller;

import com.occasio.dto.event.EventRequest;
import com.occasio.dto.event.EventResponse;
import com.occasio.service.OrganizerEventService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Organizer event management. The service checks that the organizer owns the event.
 * Required service methods: OrganizerEventService.create, listOwn, getOwn, update, submit, cancel.
 */
@RestController
@RequestMapping("/organizer/events")
public class OrganizerEventController {

    private final OrganizerEventService organizerEventService;

    public OrganizerEventController(OrganizerEventService organizerEventService) {
        this.organizerEventService = organizerEventService;
    }

    @PostMapping
    public ResponseEntity<EventResponse> create(Authentication authentication,
                                                @Valid @RequestBody EventRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(organizerEventService.create(userId(authentication), request));
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> list(Authentication authentication) {
        return ResponseEntity.ok(organizerEventService.listOwn(userId(authentication)));
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventResponse> get(Authentication authentication, @PathVariable Long eventId) {
        return ResponseEntity.ok(organizerEventService.getOwn(userId(authentication), eventId));
    }

    @PatchMapping("/{eventId}")
    public ResponseEntity<EventResponse> update(Authentication authentication,
                                                @PathVariable Long eventId,
                                                @Valid @RequestBody EventRequest request) {
        return ResponseEntity.ok(organizerEventService.update(userId(authentication), eventId, request));
    }

    @PostMapping("/{eventId}/submit")
    public ResponseEntity<EventResponse> submit(Authentication authentication, @PathVariable Long eventId) {
        return ResponseEntity.ok(organizerEventService.submit(userId(authentication), eventId));
    }

    @PostMapping("/{eventId}/cancel")
    public ResponseEntity<EventResponse> cancel(Authentication authentication, @PathVariable Long eventId) {
        return ResponseEntity.ok(organizerEventService.cancel(userId(authentication), eventId));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
