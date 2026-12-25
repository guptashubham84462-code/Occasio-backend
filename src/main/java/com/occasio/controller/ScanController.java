package com.occasio.controller;

import com.occasio.dto.scan.ScanLogResponse;
import com.occasio.dto.scan.ScanRequest;
import com.occasio.dto.scan.ScanResponse;
import com.occasio.service.TicketScanService;
import com.occasio.service.WorkPassScanService;
import com.occasio.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Scanner endpoints. Enjoy tickets and Work Passes use separate routes and services so their
 * lifecycles never mix. Both routes write to the shared ScanLog through their own services.
 * Required service methods: TicketScanService.scan(Long staffId, ScanRequest),
 * WorkPassScanService.scan(Long staffId, ScanRequest), AttendanceService.scanLog(Long staffId, Long eventId).
 */
@RestController
@RequestMapping("/organizer/scan")
public class ScanController {

    private final TicketScanService ticketScanService;
    private final WorkPassScanService workPassScanService;
    private final AttendanceService attendanceService;

    public ScanController(TicketScanService ticketScanService,
                          WorkPassScanService workPassScanService,
                          AttendanceService attendanceService) {
        this.ticketScanService = ticketScanService;
        this.workPassScanService = workPassScanService;
        this.attendanceService = attendanceService;
    }

    @PostMapping("/ticket")
    public ResponseEntity<ScanResponse> scanTicket(Authentication authentication,
                                                   @Valid @RequestBody ScanRequest request) {
        return ResponseEntity.ok(ticketScanService.scan(userId(authentication), request));
    }

    @PostMapping("/work-pass")
    public ResponseEntity<ScanResponse> scanWorkPass(Authentication authentication,
                                                     @Valid @RequestBody ScanRequest request) {
        return ResponseEntity.ok(workPassScanService.scan(userId(authentication), request));
    }

    @GetMapping("/log")
    public ResponseEntity<List<ScanLogResponse>> scanLog(Authentication authentication,
                                                         @RequestParam Long eventId) {
        return ResponseEntity.ok(attendanceService.scanLog(userId(authentication), eventId));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
