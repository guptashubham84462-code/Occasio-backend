package com.occasio.repository;

import com.occasio.entity.EmailOtp;
import com.occasio.entity.User;
import com.occasio.enums.OtpPurpose;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EmailOtpRepository extends JpaRepository<EmailOtp, Long> {

    List<EmailOtp> findByUserAndPurposeAndConsumedAtIsNull(User user, OtpPurpose purpose);

    Optional<EmailOtp> findTopByUserAndPurposeAndConsumedAtIsNullOrderByCreatedAtDesc(User user, OtpPurpose purpose);
}
