package com.occasio.repository;

import com.occasio.entity.AttendanceRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long> {

    Optional<AttendanceRecord> findByApplicationId(Long applicationId);

    Optional<AttendanceRecord> findByApplicationParticipantIdAndApplicationId(Long participantId, Long applicationId);

    List<AttendanceRecord> findByApplicationParticipantIdOrderByUpdatedAtDesc(Long participantId);

    List<AttendanceRecord> findByApplication_Event_Organizer_IdOrderByUpdatedAtDesc(Long organizerId);
}
