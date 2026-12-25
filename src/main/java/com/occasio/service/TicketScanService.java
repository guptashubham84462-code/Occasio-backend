package com.occasio.service;

import com.occasio.dto.scan.ScanRequest;
import com.occasio.dto.scan.ScanResponse;
import org.springframework.stereotype.Service;

/**
 * Module 6: Enjoy entry scan. ACTIVE -> USED only, atomically. Checks staff assignment and event scope.
 * Must not handle Work Passes.
 */
@Service
public class TicketScanService {

    public ScanResponse scan(Long staffId, ScanRequest request) {
        throw new UnsupportedOperationException("Module 6: TicketScanService.scan not implemented");
    }
}
