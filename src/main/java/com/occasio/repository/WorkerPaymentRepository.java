package com.occasio.repository;

import com.occasio.entity.WorkerPayment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface WorkerPaymentRepository extends JpaRepository<WorkerPayment, Long> {

    Optional<WorkerPayment> findByApplicationId(Long applicationId);

    List<WorkerPayment> findByApplicationParticipantIdOrderByUpdatedAtDesc(Long participantId);

    List<WorkerPayment> findByApplication_Event_Organizer_IdOrderByUpdatedAtDesc(Long organizerId);
}
