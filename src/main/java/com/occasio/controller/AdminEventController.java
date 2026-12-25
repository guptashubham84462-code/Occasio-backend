package com.occasio.controller;

import com.occasio.dto.admin.AdminApplicationResponse;
import com.occasio.dto.admin.AdminBookingResponse;
import com.occasio.dto.admin.AdminCreditEntryResponse;
import com.occasio.dto.admin.AdminPaymentResponse;
import com.occasio.dto.common.ReviewDecisionRequest;
import com.occasio.dto.event.EventResponse;
import com.occasio.service.BookingService;
import com.occasio.service.CreditService;
import com.occasio.service.EventApprovalService;
import com.occasio.service.WorkApplicationService;
import com.occasio.service.WorkerPaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Admin event review and read-only oversight. Access is limited to ADMIN by SecurityConfig.
 * Admin reads call the domain services that own the data.
 * Required service methods: EventApprovalService.listPending(), approve(Long adminId, Long eventId, ReviewDecisionRequest),
 * reject(Long adminId, Long eventId, ReviewDecisionRequest), BookingService.listAllForAdmin(),
 * WorkApplicationService.listAllForAdmin(), WorkerPaymentService.listAllForAdmin(), CreditService.ledgerForAdmin().
 */
@RestController
@RequestMapping("/admin")
public class AdminEventController {

    private final EventApprovalService eventApprovalService;
    private final BookingService bookingService;
    private final WorkApplicationService workApplicationService;
    private final WorkerPaymentService workerPaymentService;
    private final CreditService creditService;

    public AdminEventController(EventApprovalService eventApprovalService,
                                BookingService bookingService,
                                WorkApplicationService workApplicationService,
                                WorkerPaymentService workerPaymentService,
                                CreditService creditService) {
        this.eventApprovalService = eventApprovalService;
        this.bookingService = bookingService;
        this.workApplicationService = workApplicationService;
        this.workerPaymentService = workerPaymentService;
        this.creditService = creditService;
    }

    @GetMapping("/events/pending")
    public ResponseEntity<List<EventResponse>> pendingEvents() {
        return ResponseEntity.ok(eventApprovalService.listPending());
    }

    @PostMapping("/events/{eventId}/approve")
    public ResponseEntity<EventResponse> approve(Authentication authentication,
                                                 @PathVariable Long eventId,
                                                 @Valid @RequestBody ReviewDecisionRequest request) {
        return ResponseEntity.ok(eventApprovalService.approve(userId(authentication), eventId, request));
    }

    @PostMapping("/events/{eventId}/reject")
    public ResponseEntity<EventResponse> reject(Authentication authentication,
                                                @PathVariable Long eventId,
                                                @Valid @RequestBody ReviewDecisionRequest request) {
        return ResponseEntity.ok(eventApprovalService.reject(userId(authentication), eventId, request));
    }

    @GetMapping("/bookings")
    public ResponseEntity<List<AdminBookingResponse>> bookings() {
        return ResponseEntity.ok(bookingService.listAllForAdmin());
    }

    @GetMapping("/applications")
    public ResponseEntity<List<AdminApplicationResponse>> applications() {
        return ResponseEntity.ok(workApplicationService.listAllForAdmin());
    }

    @GetMapping("/payments")
    public ResponseEntity<List<AdminPaymentResponse>> payments() {
        return ResponseEntity.ok(workerPaymentService.listAllForAdmin());
    }

    @GetMapping("/credits")
    public ResponseEntity<List<AdminCreditEntryResponse>> credits() {
        return ResponseEntity.ok(creditService.ledgerForAdmin());
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
