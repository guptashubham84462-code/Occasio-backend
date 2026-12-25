package com.occasio.repository;

import com.occasio.entity.ScanLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ScanLogRepository extends JpaRepository<ScanLog, Long> {

    /** Scan history for one organizer's events, newest first. */
    List<ScanLog> findTop100ByEvent_Organizer_IdOrderByCreatedAtDesc(Long organizerId);
}
