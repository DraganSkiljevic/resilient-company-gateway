package com.solution.search_service.search.controller.mapper;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.SearchOutcome;
import com.solution.search_service.search.controller.dto.SearchResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.ReportingPolicy;

import java.time.LocalDate;
import java.util.List;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface SearchOutcomeMapper {

    @Mapping(target = "firstResult", source = "results", qualifiedByName = "extractFirstResult")
    @Mapping(target = "otherResults", source = "results", qualifiedByName = "extractOtherResults")
    SearchResponseDTO.Result toResult(SearchOutcome outcome);

    @Mapping(source = "registrationDate", target = "registrationDate", qualifiedByName = "localDateToString")
    SearchResponseDTO.CompanyResult toCompanyResult(CompanyRecord record);

    List<SearchResponseDTO.CompanyResult> toCompanyResults(List<CompanyRecord> records);

    @Named("localDateToString")
    default String localDateToString(LocalDate date) {
        return date != null ? date.toString() : null;
    }

    @Named("extractFirstResult")
    default CompanyRecord extractFirstResult(List<CompanyRecord> results) {
        return results != null && !results.isEmpty() ? results.getFirst() : null;
    }

    @Named("extractOtherResults")
    default List<CompanyRecord> extractOtherResults(List<CompanyRecord> results) {
        return results != null && results.size() > 1 ? results.subList(1, results.size()) : null;
    }
}

