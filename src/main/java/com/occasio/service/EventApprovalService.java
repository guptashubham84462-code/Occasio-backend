package com.occasio.service;

import com.occasio.dto.common.ReviewDecisionRequest;
import com.occasio.dto.event.EventResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 3: admin approval. Approve or reject records the admin and a note.
 * Credit consume on approval and release on rejection are added in Module 4.
 */
@Service
public class EventApprovalService {

    public List<EventResponse> listPending() {
        throw new UnsupportedOperationException("Module 3: EventApprovalService.listPending not implemented");
    }

    public EventResponse approve(Long adminId, Long eventId, ReviewDecisionRequest request) {
        throw new UnsupportedOperationException("Module 3: EventApprovalService.approve not implemented");
    }

    public EventResponse reject(Long adminId, Long eventId, ReviewDecisionRequest request) {
        throw new UnsupportedOperationException("Module 3: EventApprovalService.reject not implemented");
    }
}
