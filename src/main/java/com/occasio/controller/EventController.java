package com.occasio.controller;

import com.occasio.dto.event.EventResponse;
import com.occasio.service.EventService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Public event browsing. Only APPROVED events are returned (enforced in EventService).
 * Required service methods: EventService.listApproved(), getApproved(Long eventId).
 */
@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> list() {
        return ResponseEntity.ok(eventService.listApproved());
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<EventResponse> get(@PathVariable Long eventId) {
        return ResponseEntity.ok(eventService.getApproved(eventId));
    }
}
