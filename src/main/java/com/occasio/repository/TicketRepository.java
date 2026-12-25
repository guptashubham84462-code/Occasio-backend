package com.occasio.repository;

import com.occasio.entity.Ticket;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByTokenHash(String tokenHash);

    List<Ticket> findByBookingId(Long bookingId);

    /** Row lock so two scanners cannot both mark the same ticket used. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select t from Ticket t where t.tokenHash = :tokenHash")
    Optional<Ticket> lockByTokenHash(@Param("tokenHash") String tokenHash);
}
