package com.occasio.service;

import com.occasio.dto.attendance.AttendanceResponse;
import com.occasio.dto.attendance.OrganizerAttendanceResponse;
import com.occasio.dto.scan.ScanLogResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 8: attendance views and manual fallback. Manual actions need a reason and are logged as new events.
 * ABSENT is derived only after the attendance window closes (window rules are a DECISION REQUIRED item).
 */
@Service
public class AttendanceService {

    /** Scheduled processing is pending a product decision on attendance windows and grace periods. */
    public void markClosedWindowsAbsent() {
        throw new UnsupportedOperationException("Attendance window processing is not implemented");
    }

    public List<AttendanceResponse> listForParticipant(Long participantId) {
        throw new UnsupportedOperationException("Module 8: AttendanceService.listForParticipant not implemented");
    }

    public List<OrganizerAttendanceResponse> listForOrganizerEvent(Long organizerId, Long eventId) {
        throw new UnsupportedOperationException("Module 8: AttendanceService.listForOrganizerEvent not implemented");
    }

    public OrganizerAttendanceResponse recordManual(Long organizerId, Long applicationId, String action, String reason) {
        throw new UnsupportedOperationException("Module 8: AttendanceService.recordManual not implemented");
    }

    public List<ScanLogResponse> scanLog(Long organizerId, Long eventId) {
        throw new UnsupportedOperationException("Module 8: AttendanceService.scanLog not implemented");
    }
}
