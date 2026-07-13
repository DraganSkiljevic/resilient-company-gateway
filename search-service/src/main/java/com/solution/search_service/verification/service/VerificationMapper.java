package com.solution.search_service.verification.service;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.SearchOutcome;
import com.solution.search_service.verification.controller.dto.VerificationResponseDTO;
import com.solution.search_service.verification.domain.VerificationRecord;
import lombok.extern.slf4j.Slf4j;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.beans.factory.annotation.Autowired;
import tools.jackson.core.JacksonException;
import tools.jackson.databind.ObjectMapper;

import java.time.LocalDateTime;
import java.util.List;

@Mapper(componentModel = "spring")
@Slf4j
public abstract class VerificationMapper {

    @Autowired
    ObjectMapper objectMapper;

    public VerificationRecord map(String verificationId, String queryText, SearchOutcome outcome, LocalDateTime timestamp) {
        String resultJson;
        try {
            resultJson = objectMapper.writeValueAsString(outcome);
        } catch (JacksonException e) {
            log.error("Failed to serialize search outcome for verificationId: {}", verificationId, e);
            resultJson = "{\"error\": \"Failed to serialize result\"}";
        }

        return VerificationRecord.builder()
                .verificationId(verificationId)
                .queryText(queryText)
                .timestamp(timestamp)
                .result(resultJson)
                .build();
    }

    public VerificationResponseDTO toResponseDTO(VerificationRecord record) {
        SearchOutcome outcome;
        try {
            outcome = objectMapper.readValue(record.getResult(), SearchOutcome.class);
        } catch (JacksonException e) {
            log.error("Failed to deserialize result for verificationId: {}", record.getVerificationId(), e);
            return VerificationResponseDTO.builder()
                    .verificationId(record.getVerificationId())
                    .queryText(record.getQueryText())
                    .timestamp(record.getTimestamp())
                    .build();
        }

        return toResponseDTO(record, outcome);
    }

    @Mapping(target = "verificationId", source = "record.verificationId")
    @Mapping(target = "queryText", source = "record.queryText")
    @Mapping(target = "timestamp", source = "record.timestamp")
    @Mapping(target = "source", source = "outcome.source")
    @Mapping(target = "result", source = "outcome")
    abstract VerificationResponseDTO toResponseDTO(VerificationRecord record, SearchOutcome outcome);

    @Mapping(target = "status", source = "status")
    @Mapping(target = "firstResult", expression = "java(toCompanyResult(extractFirstResult(outcome.results())))")
    @Mapping(target = "otherResults", expression = "java(mapCompanyResults(extractOtherResults(outcome.results())))")
    abstract VerificationResponseDTO.Result toResult(SearchOutcome outcome);

    @Mapping(target = "registrationDate", source = "registrationDate")
    abstract VerificationResponseDTO.CompanyResult toCompanyResult(CompanyRecord companyRecord);

    abstract List<VerificationResponseDTO.CompanyResult> mapCompanyResults(List<CompanyRecord> records);

    CompanyRecord extractFirstResult(List<CompanyRecord> results) {
        return results != null && !results.isEmpty() ? results.getFirst() : null;
    }

    List<CompanyRecord> extractOtherResults(List<CompanyRecord> results) {
        return results != null && results.size() > 1 ? results.subList(1, results.size()) : null;
    }
}
