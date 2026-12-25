package com.occasio.service;

import com.occasio.dto.admin.AdminPaymentResponse;
import com.occasio.dto.workerpayment.MarkPaidRequest;
import com.occasio.dto.workerpayment.OrganizerPaymentResponse;
import com.occasio.dto.workerpayment.ParticipantPaymentResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 9: organizer-reported direct UPI payments. Status source is ORGANIZER_REPORTED.
 * The platform does not verify transfers and does not hold funds.
 */
@Service
public class WorkerPaymentService {

    public OrganizerPaymentResponse markPaid(Long organizerId, Long applicationId, MarkPaidRequest request) {
        throw new UnsupportedOperationException("Module 9: WorkerPaymentService.markPaid not implemented");
    }

    public List<OrganizerPaymentResponse> listForOrganizer(Long organizerId) {
        throw new UnsupportedOperationException("Module 9: WorkerPaymentService.listForOrganizer not implemented");
    }

    public List<ParticipantPaymentResponse> listForParticipant(Long participantId) {
        throw new UnsupportedOperationException("Module 9: WorkerPaymentService.listForParticipant not implemented");
    }

    public List<AdminPaymentResponse> listAllForAdmin() {
        throw new UnsupportedOperationException("Module 9: WorkerPaymentService.listAllForAdmin not implemented");
    }
}
