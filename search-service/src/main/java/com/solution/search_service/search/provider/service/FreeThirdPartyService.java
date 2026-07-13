package com.solution.search_service.search.provider.service;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.enums.ProviderType;
import com.solution.search_service.common.exception.ProviderUnavailableException;
import com.solution.search_service.search.provider.client.FreeThirdPartyClient;
import com.solution.search_service.search.provider.dto.FreeCompanyResponse;
import com.solution.search_service.search.provider.mapper.FreeCompanyMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpServerErrorException;

import java.util.List;

@Slf4j
@Component
@Order(1)
@RequiredArgsConstructor
public class FreeThirdPartyService implements ThirdPartyClientStrategy {

    private final FreeThirdPartyClient freeThirdPartyClient;
    private final FreeCompanyMapper freeCompanyMapper;

    @Override
    public ProviderType getProviderType() {
        return ProviderType.FREE;
    }

    @Override
    public List<CompanyRecord> search(String query) throws ProviderUnavailableException {
        try {
            log.info("Calling FREE third-party service with query: {}", query);
            List<FreeCompanyResponse> responses = freeThirdPartyClient.search(query);
            log.info("FREE third-party service returned {} results", responses.size());
            return responses.stream()
                    .map(freeCompanyMapper::toCompanyRecord)
                    .toList();
        } catch (HttpServerErrorException ex) {
            log.warn("FREE third-party service returned error: {}", ex.getStatusCode());
            throw new ProviderUnavailableException("FREE third-party service is unavailable", ex);
        }
    }
}

