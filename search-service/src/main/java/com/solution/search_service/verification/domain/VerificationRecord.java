package com.solution.search_service.verification.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "verifications")
public class VerificationRecord {

    @Id
    @Column(name = "verification_id")
    private String verificationId;

    @Column(name = "query_text", nullable = false)
    private String queryText;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "result", columnDefinition = "TEXT", nullable = false)
    private String result;
}

