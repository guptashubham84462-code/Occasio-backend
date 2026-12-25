package com.occasio.repository;

import com.occasio.entity.CreditLedgerEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CreditLedgerRepository extends JpaRepository<CreditLedgerEntry, Long> {

    /** Balance = sum of all signed changes. Ledger rows are never edited. */
    @Query("select coalesce(sum(c.changeAmount), 0) from CreditLedgerEntry c where c.organizer.id = :organizerId")
    long sumBalance(@Param("organizerId") Long organizerId);

    List<CreditLedgerEntry> findByOrganizerIdOrderByCreatedAtDesc(Long organizerId);

    boolean existsByIdempotencyKey(String idempotencyKey);
}
