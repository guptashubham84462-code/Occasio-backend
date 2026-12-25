package com.occasio.service;

import com.occasio.dto.admin.AdminComplaintResponse;
import com.occasio.dto.dispute.ComplaintRequest;
import com.occasio.dto.dispute.ComplaintResolutionRequest;
import com.occasio.dto.dispute.ComplaintResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 9: payment complaints. One active complaint per unresolved payment.
 * Organizer cannot delete a complaint. Resolution is audited. The original payment record is kept.
 */
@Service
public class DisputeService {

    public ComplaintResponse raise(Long participantId, Long paymentId, ComplaintRequest request) {
        throw new UnsupportedOperationException("Module 9: DisputeService.raise not implemented");
    }

    public List<ComplaintResponse> listForParticipant(Long participantId) {
        throw new UnsupportedOperationException("Module 9: DisputeService.listForParticipant not implemented");
    }

    public List<AdminComplaintResponse> listAllForAdmin() {
        throw new UnsupportedOperationException("Module 9: DisputeService.listAllForAdmin not implemented");
    }

    public ComplaintResponse resolve(Long adminId, Long complaintId, ComplaintResolutionRequest request) {
        throw new UnsupportedOperationException("Module 9: DisputeService.resolve not implemented");
    }
}
