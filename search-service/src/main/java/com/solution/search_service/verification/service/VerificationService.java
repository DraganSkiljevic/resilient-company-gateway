package com.solution.search_service.verification.service;

import com.solution.search_service.common.exception.VerificationNotFoundException;
import com.solution.search_service.common.domain.SearchOutcome;
import com.solution.search_service.verification.controller.dto.VerificationResponseDTO;
import com.solution.search_service.verification.domain.VerificationRecord;
import com.solution.search_service.verification.repository.VerificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Slf4j
@Service
@RequiredArgsConstructor
public class VerificationService {

    private final VerificationRepository verificationRepository;
    private final VerificationMapper verificationMapper;

    public void save(String verificationId, String queryText, SearchOutcome outcome, LocalDateTime timestamp) {
        VerificationRecord verification = verificationMapper.map(verificationId, queryText, outcome, timestamp);

        verificationRepository.save(verification);
        log.info("Verification saved with id: {}", verificationId);
    }

    public VerificationResponseDTO findById(String verificationId) {
        VerificationRecord record = verificationRepository.findById(verificationId)
                .orElseThrow(() -> new VerificationNotFoundException(verificationId));

        return verificationMapper.toResponseDTO(record);
    }
}




