package com.occasio.repository;

import com.occasio.entity.Dispute;
import com.occasio.enums.DisputeStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DisputeRepository extends JpaRepository<Dispute, Long> {

    /** One open complaint per payment. */
    boolean existsByWorkerPaymentIdAndStatus(Long workerPaymentId, DisputeStatus status);

    List<Dispute> findByRaisedByIdOrderByCreatedAtDesc(Long raisedById);

    List<Dispute> findByStatusOrderByCreatedAtAsc(DisputeStatus status);
}
