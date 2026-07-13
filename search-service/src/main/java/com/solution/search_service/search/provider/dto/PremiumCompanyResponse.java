package com.solution.search_service.search.provider.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PremiumCompanyResponse {

    private String companyIdentificationNumber;
    private String companyName;
    private String registrationDate;
    private String companyFullAddress;
    private Boolean isActive;
}

