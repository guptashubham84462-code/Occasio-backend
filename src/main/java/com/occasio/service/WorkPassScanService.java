package com.occasio.service;

import com.occasio.dto.scan.ScanRequest;
import com.occasio.dto.scan.ScanResponse;
import org.springframework.stereotype.Service;

/**
 * Module 8: Work Pass check-in and check-out.
 * Check-in: NOT_CHECKED_IN -> CHECKED_IN. Check-out: CHECKED_IN -> COMPLETED. Must not handle Enjoy tickets.
 */
@Service
public class WorkPassScanService {

    public ScanResponse scan(Long staffId, ScanRequest request) {
        throw new UnsupportedOperationException("Module 8: WorkPassScanService.scan not implemented");
    }
}
