package com.occasio.service;

import com.occasio.dto.admin.AdminCreditEntryResponse;
import com.occasio.dto.credit.CreditPurchaseRequest;
import com.occasio.dto.credit.CreditSummaryResponse;
import com.occasio.dto.payment.PaymentOrderResponse;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Module 4: organizer credits. Package is Rs 100 for 3 credits, decided on the server.
 * Credits are granted only by the verified webhook, idempotently. The ledger is append-only.
 */
@Service
public class CreditService {

    public CreditSummaryResponse summaryFor(Long organizerUserId) {
        throw new UnsupportedOperationException("Module 4: CreditService.summaryFor not implemented");
    }

    public PaymentOrderResponse createPurchaseOrder(Long organizerUserId, CreditPurchaseRequest request) {
        throw new UnsupportedOperationException("Module 4: CreditService.createPurchaseOrder not implemented");
    }

    public List<AdminCreditEntryResponse> ledgerForAdmin() {
        throw new UnsupportedOperationException("Module 4: CreditService.ledgerForAdmin not implemented");
    }
}
