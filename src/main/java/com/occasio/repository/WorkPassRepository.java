package com.occasio.repository;

import com.occasio.entity.WorkPass;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface WorkPassRepository extends JpaRepository<WorkPass, Long> {

    Optional<WorkPass> findByTokenHash(String tokenHash);

    Optional<WorkPass> findByApplicationId(Long applicationId);
}
