package com.solution.third_party.dto;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PremiumCompanyDto {

    private String companyIdentificationNumber;
    private String companyName;
    private String registrationDate;
    @JsonAlias("fullAddress")
    private String companyFullAddress;
    private Boolean isActive;
}



