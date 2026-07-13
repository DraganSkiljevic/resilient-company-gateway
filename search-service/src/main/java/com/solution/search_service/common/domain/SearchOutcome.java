package com.solution.search_service.common.domain;

import com.solution.search_service.common.domain.enums.ProviderType;
import com.solution.search_service.common.domain.enums.SearchResultStatus;

import java.util.List;

public record SearchOutcome(
        SearchResultStatus status,
        List<CompanyRecord> results,
        ProviderType source) {
}

