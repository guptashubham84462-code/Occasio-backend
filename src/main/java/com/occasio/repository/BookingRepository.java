package com.occasio.repository;

import com.occasio.entity.Booking;
import com.occasio.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserIdOrderByCreatedAtDesc(Long userId);

    Optional<Booking> findByIdAndUserId(Long id, Long userId);

    /** Seats held by bookings that still count against capacity. */
    @Query("select coalesce(sum(b.quantity), 0) from Booking b "
            + "where b.event.id = :eventId and b.status in :statuses")
    long countSeats(@Param("eventId") Long eventId, @Param("statuses") Collection<BookingStatus> statuses);

    /** Pending bookings whose reservation has run out. Used by the expiry job. */
    List<Booking> findByStatusAndReservationExpiresAtBefore(BookingStatus status, Instant now);
}
