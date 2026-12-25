package com.occasio.repository;

import com.occasio.entity.CreditPurchase;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CreditPurchaseRepository extends JpaRepository<CreditPurchase, Long> {

    Optional<CreditPurchase> findByRazorpayOrderId(String razorpayOrderId);

    List<CreditPurchase> findByOrganizerIdOrderByCreatedAtDesc(Long organizerId);
}
