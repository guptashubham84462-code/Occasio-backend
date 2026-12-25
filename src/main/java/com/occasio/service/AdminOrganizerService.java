package com.occasio.service;

import com.occasio.dto.common.ReviewDecisionRequest;
import com.occasio.dto.organizer.AdminOrganizerResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/** Module 3: admin organizer verification. Decisions are audited with reviewer and timestamp. */
@Service
public class AdminOrganizerService {

    public List<AdminOrganizerResponse> list(String status) {
        throw new UnsupportedOperationException("Module 3: AdminOrganizerService.list not implemented");
    }

    public AdminOrganizerResponse get(Long organizerId) {
        throw new UnsupportedOperationException("Module 3: AdminOrganizerService.get not implemented");
    }

    public AdminOrganizerResponse review(Long adminId, Long organizerId, ReviewDecisionRequest request) {
        throw new UnsupportedOperationException("Module 3: AdminOrganizerService.review not implemented");
    }
}
