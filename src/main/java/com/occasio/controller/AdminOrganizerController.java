package com.occasio.controller;

import com.occasio.dto.common.ReviewDecisionRequest;
import com.occasio.dto.organizer.AdminOrganizerResponse;
import com.occasio.service.AdminOrganizerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Admin organizer verification. Every decision is recorded with reviewer and timestamp.
 * Required service methods: AdminOrganizerService.list(String status), get(Long organizerId),
 * review(Long adminId, Long organizerId, ReviewDecisionRequest).
 */
@RestController
@RequestMapping("/admin/organizers")
public class AdminOrganizerController {

    private final AdminOrganizerService adminOrganizerService;

    public AdminOrganizerController(AdminOrganizerService adminOrganizerService) {
        this.adminOrganizerService = adminOrganizerService;
    }

    @GetMapping
    public ResponseEntity<List<AdminOrganizerResponse>> list(@RequestParam(required = false) String status) {
        return ResponseEntity.ok(adminOrganizerService.list(status));
    }

    @GetMapping("/{organizerId}")
    public ResponseEntity<AdminOrganizerResponse> get(@PathVariable Long organizerId) {
        return ResponseEntity.ok(adminOrganizerService.get(organizerId));
    }

    @PostMapping("/{organizerId}/review")
    public ResponseEntity<AdminOrganizerResponse> review(Authentication authentication,
                                                         @PathVariable Long organizerId,
                                                         @Valid @RequestBody ReviewDecisionRequest request) {
        return ResponseEntity.ok(adminOrganizerService.review(userId(authentication), organizerId, request));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
