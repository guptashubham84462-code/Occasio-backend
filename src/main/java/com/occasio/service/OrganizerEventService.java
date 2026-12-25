package com.occasio.service;

import com.occasio.dto.event.EventRequest;
import com.occasio.dto.event.EventResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 3: organizer event lifecycle. Ownership is checked on every call.
 * Submit requires a verified organizer and a credit reservation (Module 4). Cancel is an explicit workflow.
 */
@Service
public class OrganizerEventService {

    public EventResponse create(Long organizerUserId, EventRequest request) {
        throw new UnsupportedOperationException("Module 3: OrganizerEventService.create not implemented");
    }

    public List<EventResponse> listOwn(Long organizerUserId) {
        throw new UnsupportedOperationException("Module 3: OrganizerEventService.listOwn not implemented");
    }

    public EventResponse getOwn(Long organizerUserId, Long eventId) {
        throw new UnsupportedOperationException("Module 3: OrganizerEventService.getOwn not implemented");
    }

    public EventResponse update(Long organizerUserId, Long eventId, EventRequest request) {
        throw new UnsupportedOperationException("Module 3: OrganizerEventService.update not implemented");
    }

    public EventResponse submit(Long organizerUserId, Long eventId) {
        throw new UnsupportedOperationException("Module 3: OrganizerEventService.submit not implemented");
    }

    public EventResponse cancel(Long organizerUserId, Long eventId) {
        throw new UnsupportedOperationException("Module 3: OrganizerEventService.cancel not implemented");
    }
}
