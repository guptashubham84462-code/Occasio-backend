package com.occasio.service;

import com.occasio.dto.event.EventResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/** Module 3: public browsing. Returns only APPROVED events and only public fields. */
@Service
public class EventService {

    public List<EventResponse> listApproved() {
        throw new UnsupportedOperationException("Module 3: EventService.listApproved not implemented");
    }

    public EventResponse getApproved(Long eventId) {
        throw new UnsupportedOperationException("Module 3: EventService.getApproved not implemented");
    }
}
