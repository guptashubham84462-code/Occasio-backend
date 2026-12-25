package com.occasio.service;

import com.occasio.dto.admin.AdminApplicationResponse;
import com.occasio.dto.workpay.ApplicationDecisionRequest;
import com.occasio.dto.workpay.ApplicationRequest;
import com.occasio.dto.workpay.OrganizerApplicationResponse;
import com.occasio.dto.workpay.WorkApplicationResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 7: Work-Pay applications. One active application per participant per event.
 * Acceptance is atomic with the capacity check. Only the owning organizer may decide.
 */
@Service
public class WorkApplicationService {

    public WorkApplicationResponse apply(Long participantId, Long eventId, ApplicationRequest request) {
        throw new UnsupportedOperationException("Module 7: WorkApplicationService.apply not implemented");
    }

    public List<WorkApplicationResponse> listForParticipant(Long participantId) {
        throw new UnsupportedOperationException("Module 7: WorkApplicationService.listForParticipant not implemented");
    }

    public WorkApplicationResponse withdraw(Long participantId, Long applicationId) {
        throw new UnsupportedOperationException("Module 7: WorkApplicationService.withdraw not implemented");
    }

    public List<OrganizerApplicationResponse> listForOrganizerEvent(Long organizerId, Long eventId) {
        throw new UnsupportedOperationException("Module 7: WorkApplicationService.listForOrganizerEvent not implemented");
    }

    public OrganizerApplicationResponse accept(Long organizerId, Long applicationId) {
        throw new UnsupportedOperationException("Module 7: WorkApplicationService.accept not implemented");
    }

    public OrganizerApplicationResponse reject(Long organizerId, Long applicationId, ApplicationDecisionRequest request) {
        throw new UnsupportedOperationException("Module 7: WorkApplicationService.reject not implemented");
    }

    public List<AdminApplicationResponse> listAllForAdmin() {
        throw new UnsupportedOperationException("Module 7: WorkApplicationService.listAllForAdmin not implemented");
    }
}
