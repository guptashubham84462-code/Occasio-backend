package com.occasio.controller;

import com.occasio.dto.workerpayment.MarkPaidRequest;
import com.occasio.dto.workerpayment.OrganizerPaymentResponse;
import com.occasio.dto.workerpayment.ParticipantPaymentResponse;
import com.occasio.service.WorkerPaymentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Organizer-reported direct UPI payments. Status is ORGANIZER_REPORTED, never verified.
 * The platform does not move money.
 * Required service methods: WorkerPaymentService.markPaid(Long organizerId, Long applicationId, MarkPaidRequest),
 * listForOrganizer(Long), listForParticipant(Long).
 */
@RestController
public class WorkerPaymentController {

    private final WorkerPaymentService workerPaymentService;

    public WorkerPaymentController(WorkerPaymentService workerPaymentService) {
        this.workerPaymentService = workerPaymentService;
    }

    @PostMapping("/organizer/applications/{applicationId}/worker-payments")
    public ResponseEntity<OrganizerPaymentResponse> markPaid(Authentication authentication,
                                                             @PathVariable Long applicationId,
                                                             @Valid @RequestBody MarkPaidRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workerPaymentService.markPaid(userId(authentication), applicationId, request));
    }

    @GetMapping("/organizer/payments")
    public ResponseEntity<List<OrganizerPaymentResponse>> organizerPayments(Authentication authentication) {
        return ResponseEntity.ok(workerPaymentService.listForOrganizer(userId(authentication)));
    }

    @GetMapping("/participant/payments")
    public ResponseEntity<List<ParticipantPaymentResponse>> participantPayments(Authentication authentication) {
        return ResponseEntity.ok(workerPaymentService.listForParticipant(userId(authentication)));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
