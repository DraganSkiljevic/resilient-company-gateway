package com.solution.third_party.controller;

import com.solution.third_party.dto.PremiumCompanyDto;
import com.solution.third_party.service.PremiumCompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Random;

@Slf4j
@RestController
@RequiredArgsConstructor
public class PremiumThirdPartyController {

    private final PremiumCompanyService premiumCompanyService;
    private final Random random = new Random();

    @GetMapping("/premium-third-party")
    public ResponseEntity<List<PremiumCompanyDto>> search(@RequestParam String query) {
        if (random.nextDouble() < 0.1) {
            log.warn("PREMIUM third-party: Simulating 503 Service Unavailable for query '{}'", query);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }

        log.info("PREMIUM third-party: Searching for query '{}'", query);
        List<PremiumCompanyDto> results = premiumCompanyService.search(query);
        return ResponseEntity.ok(results);
    }
}

