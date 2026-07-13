package com.solution.search_service.search.provider.client;

import com.solution.search_service.search.provider.dto.FreeCompanyResponse;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;

import java.util.List;

@HttpExchange
public interface FreeThirdPartyClient {

    @GetExchange("/free-third-party")
    List<FreeCompanyResponse> search(@RequestParam("query") String query);
}

