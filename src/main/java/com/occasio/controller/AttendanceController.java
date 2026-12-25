package com.occasio.controller;

import com.occasio.dto.attendance.AttendanceResponse;
import com.occasio.dto.attendance.OrganizerAttendanceResponse;
import com.occasio.service.AttendanceService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Work-Pay attendance views and the controlled manual fallback.
 * Manual actions require a reason and are written as audit events; they never overwrite scan history.
 * Required service methods: AttendanceService.listForParticipant(Long),
 * listForOrganizerEvent(Long, Long), recordManual(Long organizerId, Long applicationId, String action, String reason).
 */
@RestController
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @GetMapping("/participant/attendance")
    public ResponseEntity<List<AttendanceResponse>> myAttendance(Authentication authentication) {
        return ResponseEntity.ok(attendanceService.listForParticipant(userId(authentication)));
    }

    @GetMapping("/organizer/events/{eventId}/attendance")
    public ResponseEntity<List<OrganizerAttendanceResponse>> eventAttendance(Authentication authentication,
                                                                             @PathVariable Long eventId) {
        return ResponseEntity.ok(attendanceService.listForOrganizerEvent(userId(authentication), eventId));
    }

    @PostMapping("/organizer/applications/{applicationId}/attendance/manual")
    public ResponseEntity<OrganizerAttendanceResponse> manual(Authentication authentication,
                                                              @PathVariable Long applicationId,
                                                              @RequestParam String action,
                                                              @RequestParam String reason) {
        return ResponseEntity.ok(attendanceService.recordManual(userId(authentication), applicationId, action, reason));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
