package com.solution.search_service.search.provider.mapper;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.search.provider.dto.PremiumCompanyResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PremiumCompanyMapper {

    @Mapping(source = "companyIdentificationNumber", target = "cin")
    @Mapping(source = "companyName", target = "name")
    @Mapping(source = "registrationDate", target = "registrationDate", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "companyFullAddress", target = "address")
    @Mapping(source = "isActive", target = "isActive")
    CompanyRecord toCompanyRecord(PremiumCompanyResponse response);
}

