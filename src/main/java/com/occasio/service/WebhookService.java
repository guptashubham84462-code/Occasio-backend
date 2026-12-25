package com.occasio.service;

import org.springframework.stereotype.Service;

/**
 * Module 4: Razorpay webhook. Verify signature on the raw body, store the event ID once,
 * fulfil idempotently (credits, bookings, tickets), and never trust the payload amount without checking the stored order.
 */
@Service
public class WebhookService {

    /** Scheduled reconciliation is unavailable until Razorpay order lookup is implemented. */
    public void reconcilePending() {
        throw new UnsupportedOperationException("Payment reconciliation is not implemented");
    }

    public void handle(String rawBody, String signature, String eventId) {
        throw new UnsupportedOperationException("Module 4: WebhookService.handle not implemented");
    }
}
