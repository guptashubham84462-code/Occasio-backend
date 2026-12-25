package com.occasio.repository;

import com.occasio.entity.CreditReservation;
import com.occasio.enums.CreditReservationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CreditReservationRepository extends JpaRepository<CreditReservation, Long> {

    Optional<CreditReservation> findByEventId(Long eventId);

    long countByOrganizerIdAndStatus(Long organizerId, CreditReservationStatus status);
}
