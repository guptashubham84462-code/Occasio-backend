package com.occasio.controller;

import com.occasio.service.WebhookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Razorpay server-to-server webhook. Public route (permitted in SecurityConfig).
 * The raw body must reach the service unchanged so the signature can be verified.
 * Always returns 200 for a verified event, including duplicates; invalid signatures are rejected.
 * Required service method: WebhookService.handle(String rawBody, String signature, String eventId).
 */
@RestController
@RequestMapping("/webhooks")
public class RazorpayWebhookController {

    private final WebhookService webhookService;

    public RazorpayWebhookController(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @PostMapping("/razorpay")
    public ResponseEntity<Void> handle(@RequestBody String rawBody,
                                       @RequestHeader("X-Razorpay-Signature") String signature,
                                       @RequestHeader(value = "X-Razorpay-Event-Id", required = false) String eventId) {
        webhookService.handle(rawBody, signature, eventId);
        return ResponseEntity.ok().build();
    }
}
