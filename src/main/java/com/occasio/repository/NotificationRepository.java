package com.occasio.repository;

import com.occasio.entity.Notification;
import com.occasio.enums.NotificationStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification, Long> {

    @Query("select n.id from Notification n "
            + "where n.status = :status and n.nextAttemptAt <= :now "
            + "order by n.nextAttemptAt asc")
    List<Long> findDueIds(@Param("status") NotificationStatus status,
                          @Param("now") Instant now,
                          Pageable pageable);
}
