package com.solution.search_service.search.provider.mapper;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.search.provider.dto.FreeCompanyResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface FreeCompanyMapper {

    @Mapping(source = "registrationDate", target = "registrationDate", dateFormat = "yyyy-MM-dd")
    @Mapping(source = "isActive", target = "isActive")
    CompanyRecord toCompanyRecord(FreeCompanyResponse response);
}

