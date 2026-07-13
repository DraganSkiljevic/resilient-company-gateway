package com.solution.search_service.search.provider.service;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.enums.ProviderType;
import com.solution.search_service.common.exception.ProviderUnavailableException;
import com.solution.search_service.search.provider.client.PremiumThirdPartyClient;
import com.solution.search_service.search.provider.dto.PremiumCompanyResponse;
import com.solution.search_service.search.provider.mapper.PremiumCompanyMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpServerErrorException;

import java.util.List;

@Slf4j
@Component
@Order(2)
@RequiredArgsConstructor
public class PremiumThirdPartyService implements ThirdPartyClientStrategy {

    private final PremiumThirdPartyClient premiumThirdPartyClient;
    private final PremiumCompanyMapper premiumCompanyMapper;

    @Override
    public ProviderType getProviderType() {
        return ProviderType.PREMIUM;
    }

    @Override
    public List<CompanyRecord> search(String query) throws ProviderUnavailableException {
        try {
            log.info("Calling PREMIUM third-party service with query: {}", query);
            List<PremiumCompanyResponse> responses = premiumThirdPartyClient.search(query);
            log.info("PREMIUM third-party service returned {} results", responses.size());
            return responses.stream()
                    .map(premiumCompanyMapper::toCompanyRecord)
                    .toList();
        } catch (HttpServerErrorException ex) {
            log.warn("PREMIUM third-party service returned error: {}", ex.getStatusCode());
            throw new ProviderUnavailableException("PREMIUM third-party service is unavailable", ex);
        }
    }
}

