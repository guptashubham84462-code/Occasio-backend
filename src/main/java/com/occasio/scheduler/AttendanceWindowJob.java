package com.occasio.scheduler;

import com.occasio.service.AttendanceService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

/**
 * Derives ABSENT for accepted workers whose attendance window closed without a check-in.
 * Window and grace rules are DECISION REQUIRED; this job must not run with guessed values.
 * Needs AttendanceService.markClosedWindowsAbsent() (Module 8).
 */
@Component
@ConditionalOnProperty(name = "occasio.jobs.attendance-window-enabled", havingValue = "true")
public class AttendanceWindowJob {

    private final AttendanceService attendanceService;

    public AttendanceWindowJob(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @Scheduled(fixedDelayString = "${occasio.jobs.attendance-window-ms:300000}")
    public void run() {
        attendanceService.markClosedWindowsAbsent();
    }
}
