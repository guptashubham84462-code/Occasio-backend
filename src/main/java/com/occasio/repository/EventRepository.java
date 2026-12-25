package com.occasio.repository;

import com.occasio.entity.Event;
import com.occasio.enums.EventStatus;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event, Long> {

    /** Public list: approved events that have not started yet. */
    List<Event> findByStatusAndStartsAtAfterOrderByStartsAtAsc(EventStatus status, Instant after);

    List<Event> findByOrganizerIdOrderByCreatedAtDesc(Long organizerId);

    Optional<Event> findByIdAndOrganizerId(Long id, Long organizerId);

    List<Event> findByStatusOrderByCreatedAtAsc(EventStatus status);

    /** Row lock for capacity and credit checks. Use inside a transaction. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select e from Event e where e.id = :id")
    Optional<Event> lockById(@Param("id") Long id);
}
