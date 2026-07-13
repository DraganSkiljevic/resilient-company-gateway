package com.solution.search_service.verification.repository;

import com.solution.search_service.verification.domain.VerificationRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VerificationRepository extends JpaRepository<VerificationRecord, String> {
}

