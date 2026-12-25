package com.occasio.repository;

import com.occasio.entity.WorkApplication;
import com.occasio.enums.ApplicationStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface WorkApplicationRepository extends JpaRepository<WorkApplication, Long> {

    Optional<WorkApplication> findByParticipantIdAndEventId(Long participantId, Long eventId);

    /** Duplicate check: is there already an application in one of these states? */
    boolean existsByParticipantIdAndEventIdAndStatusIn(Long participantId, Long eventId,
                                                       Collection<ApplicationStatus> statuses);

    List<WorkApplication> findByParticipantIdOrderByCreatedAtDesc(Long participantId);

    List<WorkApplication> findByEvent_Organizer_IdOrderByCreatedAtDesc(Long organizerId);

    Optional<WorkApplication> findByIdAndEvent_Organizer_Id(Long id, Long organizerId);

    long countByEventIdAndStatus(Long eventId, ApplicationStatus status);
}
