package com.occasio.scheduler;

import com.occasio.service.WebhookService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

/**
 * Re-checks payments whose webhook never arrived or failed, against Razorpay's records.
 * Mismatched amount or order is flagged for reconciliation and never fulfilled.
 * Needs WebhookService.reconcilePending() (Module 4).
 */
@Component
@ConditionalOnProperty(name = "occasio.jobs.reconciliation-enabled", havingValue = "true")
public class PaymentReconciliationJob {

    private final WebhookService webhookService;

    public PaymentReconciliationJob(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @Scheduled(fixedDelayString = "${occasio.jobs.reconciliation-ms:600000}")
    public void run() {
        webhookService.reconcilePending();
    }
}
