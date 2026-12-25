package com.occasio.controller;

import com.occasio.dto.admin.AdminComplaintResponse;
import com.occasio.dto.dispute.ComplaintRequest;
import com.occasio.dto.dispute.ComplaintResolutionRequest;
import com.occasio.dto.dispute.ComplaintResponse;
import com.occasio.service.DisputeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Payment complaints. Participants raise them, admins list and resolve them.
 * Resolution is audited in the service; the original payment record is never changed.
 * Required service methods: DisputeService.raise(Long participantId, Long paymentId, ComplaintRequest),
 * listForParticipant(Long), listAllForAdmin(), resolve(Long adminId, Long complaintId, ComplaintResolutionRequest).
 */
@RestController
public class DisputeController {

    private final DisputeService disputeService;

    public DisputeController(DisputeService disputeService) {
        this.disputeService = disputeService;
    }

    @PostMapping("/participant/payments/{paymentId}/disputes")
    public ResponseEntity<ComplaintResponse> raise(Authentication authentication,
                                                   @PathVariable Long paymentId,
                                                   @Valid @RequestBody ComplaintRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(disputeService.raise(userId(authentication), paymentId, request));
    }

    @GetMapping("/participant/complaints")
    public ResponseEntity<List<ComplaintResponse>> myComplaints(Authentication authentication) {
        return ResponseEntity.ok(disputeService.listForParticipant(userId(authentication)));
    }

    @GetMapping("/admin/complaints")
    public ResponseEntity<List<AdminComplaintResponse>> allComplaints() {
        return ResponseEntity.ok(disputeService.listAllForAdmin());
    }

    @PostMapping("/admin/complaints/{complaintId}/resolve")
    public ResponseEntity<ComplaintResponse> resolve(Authentication authentication,
                                                     @PathVariable Long complaintId,
                                                     @Valid @RequestBody ComplaintResolutionRequest request) {
        return ResponseEntity.ok(disputeService.resolve(userId(authentication), complaintId, request));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
