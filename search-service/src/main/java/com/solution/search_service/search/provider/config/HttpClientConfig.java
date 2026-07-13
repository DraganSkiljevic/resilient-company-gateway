package com.solution.search_service.search.provider.config;

import com.solution.search_service.search.provider.client.FreeThirdPartyClient;
import com.solution.search_service.search.provider.client.PremiumThirdPartyClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpClientConfig {

    @Value("${third-party.free.base-url}")
    private String freeBaseUrl;

    @Value("${third-party.premium.base-url}")
    private String premiumBaseUrl;

    @Bean
    public FreeThirdPartyClient freeThirdPartyApi() {
        RestClient restClient = RestClient.builder()
                .baseUrl(freeBaseUrl)
                .build();

        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        return factory.createClient(FreeThirdPartyClient.class);
    }

    @Bean
    public PremiumThirdPartyClient premiumThirdPartyApi() {
        RestClient restClient = RestClient.builder()
                .baseUrl(premiumBaseUrl)
                .build();

        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();
        return factory.createClient(PremiumThirdPartyClient.class);
    }
}


