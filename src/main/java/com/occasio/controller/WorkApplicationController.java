package com.occasio.controller;

import com.occasio.dto.workpay.ApplicationDecisionRequest;
import com.occasio.dto.workpay.ApplicationRequest;
import com.occasio.dto.workpay.OrganizerApplicationResponse;
import com.occasio.dto.workpay.WorkApplicationResponse;
import com.occasio.service.WorkApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Work-Pay applications: participant applies and withdraws; organizer reviews and decides.
 * The service enforces capacity, duplicate rules and ownership.
 * Required service methods: WorkApplicationService.apply, listForParticipant, withdraw,
 * listForOrganizerEvent, accept, reject.
 */
@RestController
public class WorkApplicationController {

    private final WorkApplicationService workApplicationService;

    public WorkApplicationController(WorkApplicationService workApplicationService) {
        this.workApplicationService = workApplicationService;
    }

    @PostMapping("/participant/events/{eventId}/applications")
    public ResponseEntity<WorkApplicationResponse> apply(Authentication authentication,
                                                         @PathVariable Long eventId,
                                                         @Valid @RequestBody ApplicationRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workApplicationService.apply(userId(authentication), eventId, request));
    }

    @GetMapping("/participant/applications")
    public ResponseEntity<List<WorkApplicationResponse>> myApplications(Authentication authentication) {
        return ResponseEntity.ok(workApplicationService.listForParticipant(userId(authentication)));
    }

    @PostMapping("/participant/applications/{applicationId}/withdraw")
    public ResponseEntity<WorkApplicationResponse> withdraw(Authentication authentication,
                                                            @PathVariable Long applicationId) {
        return ResponseEntity.ok(workApplicationService.withdraw(userId(authentication), applicationId));
    }

    @GetMapping("/organizer/events/{eventId}/applications")
    public ResponseEntity<List<OrganizerApplicationResponse>> listForEvent(Authentication authentication,
                                                                           @PathVariable Long eventId) {
        return ResponseEntity.ok(workApplicationService.listForOrganizerEvent(userId(authentication), eventId));
    }

    @PostMapping("/organizer/applications/{applicationId}/accept")
    public ResponseEntity<OrganizerApplicationResponse> accept(Authentication authentication,
                                                               @PathVariable Long applicationId) {
        return ResponseEntity.ok(workApplicationService.accept(userId(authentication), applicationId));
    }

    @PostMapping("/organizer/applications/{applicationId}/reject")
    public ResponseEntity<OrganizerApplicationResponse> reject(Authentication authentication,
                                                               @PathVariable Long applicationId,
                                                               @Valid @RequestBody ApplicationDecisionRequest request) {
        return ResponseEntity.ok(workApplicationService.reject(userId(authentication), applicationId, request));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
