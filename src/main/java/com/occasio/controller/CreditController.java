package com.occasio.controller;

import com.occasio.dto.credit.CreditPurchaseRequest;
import com.occasio.dto.credit.CreditSummaryResponse;
import com.occasio.dto.payment.PaymentOrderResponse;
import com.occasio.service.CreditService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * Organizer event credits. The client sends only a package code; the server decides amount and credits.
 * Required service methods: CreditService.summaryFor(Long), createPurchaseOrder(Long, CreditPurchaseRequest).
 */
@RestController
@RequestMapping("/organizer/credits")
public class CreditController {

    private final CreditService creditService;

    public CreditController(CreditService creditService) {
        this.creditService = creditService;
    }

    @GetMapping
    public ResponseEntity<CreditSummaryResponse> summary(Authentication authentication) {
        return ResponseEntity.ok(creditService.summaryFor(userId(authentication)));
    }

    @PostMapping("/purchases")
    public ResponseEntity<PaymentOrderResponse> createPurchase(Authentication authentication,
                                                               @Valid @RequestBody CreditPurchaseRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(creditService.createPurchaseOrder(userId(authentication), request));
    }

    private static Long userId(Authentication authentication) {
        return Long.valueOf(authentication.getName());
    }
}
