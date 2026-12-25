package com.occasio.repository;

import com.occasio.entity.PaymentWebhookEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PaymentWebhookEventRepository extends JpaRepository<PaymentWebhookEvent, Long> {

    Optional<PaymentWebhookEvent> findByProviderEventId(String providerEventId);

    boolean existsByProviderEventId(String providerEventId);
}
