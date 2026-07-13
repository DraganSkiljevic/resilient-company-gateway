package com.solution.search_service.search.provider.service;

import com.solution.search_service.common.domain.CompanyRecord;
import com.solution.search_service.common.domain.enums.ProviderType;
import com.solution.search_service.common.exception.ProviderUnavailableException;

import java.util.List;

public interface ThirdPartyClientStrategy {

    ProviderType getProviderType();

    List<CompanyRecord> search(String query) throws ProviderUnavailableException;
}

