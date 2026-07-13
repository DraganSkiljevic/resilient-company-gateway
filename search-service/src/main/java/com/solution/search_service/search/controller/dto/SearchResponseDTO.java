package com.solution.search_service.search.controller.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.solution.search_service.common.domain.enums.SearchResultStatus;
import lombok.Builder;

import java.util.List;

@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public record SearchResponseDTO(
        String verificationId,
        String query,
        Result result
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

