package com.solution.search_service.search.service;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.SearchOutcome;
import com.solution.search_service.common.domain.enums.ProviderType;
import com.solution.search_service.common.domain.enums.SearchResultStatus;
import com.solution.search_service.common.exception.NoResultsException;
import com.solution.search_service.common.exception.ProviderUnavailableException;
import com.solution.search_service.common.exception.ProvidersUnavailableException;
import com.solution.search_service.search.provider.service.ThirdPartyClientStrategy;
import com.solution.search_service.verification.service.VerificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class SearchService {

    private final List<ThirdPartyClientStrategy> strategies;
    private final VerificationService verificationService;

    public SearchOutcome search(String verificationId, String query) {
        boolean allProvidersDown = true;
        ProviderType source = ProviderType.NONE;

        LocalDateTime timestamp = LocalDateTime.now();

        for (ThirdPartyClientStrategy strategy : strategies) {
            try {
                List<CompanyRecord> results = strategy.search(query);
                allProvidersDown = false;

                List<CompanyRecord> activeResults = results.stream()
                        .filter(CompanyRecord::isActive)
                        .toList();

                if (!activeResults.isEmpty()) {
                    SearchOutcome outcome = new SearchOutcome(
                            SearchResultStatus.SUCCESS,
                            activeResults,
                            strategy.getProviderType()
                    );

                    source = strategy.getProviderType();

                    verificationService.save(verificationId, query, outcome, timestamp);
                    return outcome;
                }

                log.info("Provider {} returned no active results for query: {}", strategy.getProviderType(), query);

            } catch (ProviderUnavailableException ex) {
                log.warn("Provider {} is unavailable, trying next...", strategy.getProviderType());
            }
        }

        if (allProvidersDown) {
            SearchOutcome outcome = new SearchOutcome(SearchResultStatus.PROVIDERS_DOWN, List.of(), ProviderType.NONE);
            verificationService.save(verificationId, query, outcome, timestamp);
            throw new ProvidersUnavailableException("All third-party providers are currently unavailable.", verificationId, query);
        }

        SearchOutcome outcome = new SearchOutcome(SearchResultStatus.NO_RESULTS, List.of(), source);
        verificationService.save(verificationId, query, outcome, timestamp);
        throw new NoResultsException("No active companies found matching the query.", verificationId, query);
    }
}

