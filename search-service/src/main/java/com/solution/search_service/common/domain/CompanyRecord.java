package com.solution.search_service.common.domain;

import java.time.LocalDate;

public record CompanyRecord(
        String cin,
        String name,
        LocalDate registrationDate,
        String address,
        boolean isActive
) {
}

