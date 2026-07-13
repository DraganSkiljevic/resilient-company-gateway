package com.solution.search_service.verification.controller.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.solution.search_service.common.domain.enums.ProviderType;
import com.solution.search_service.common.domain.enums.SearchResultStatus;
import lombok.Builder;

import java.time.LocalDateTime;
import java.util.List;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record VerificationResponseDTO(
        String verificationId,
        String queryText,
        LocalDateTime timestamp,
        Result result,
        ProviderType source
) {
    @Builder
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public record Result(
            SearchResultStatus status,
            CompanyResult firstResult,
            @JsonInclude(JsonInclude.Include.NON_EMPTY)
            List<CompanyResult> otherResults
    ) {
    }

    @Builder
    public record CompanyResult(
            String cin,
            String name,
            String registrationDate,
            String address
    ) {
    }
}

