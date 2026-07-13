package com.solution.third_party.controller;

import com.solution.third_party.dto.FreeCompanyDto;
import com.solution.third_party.service.FreeCompanyService;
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
public class FreeThirdPartyController {

    private final FreeCompanyService freeCompanyService;
    private final Random random = new Random();

    @GetMapping("/free-third-party")
    public ResponseEntity<List<FreeCompanyDto>> search(@RequestParam String query) {
        if (random.nextDouble() < 0.4) {
            log.warn("FREE third-party: Simulating 503 Service Unavailable for query '{}'", query);
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }

        log.info("FREE third-party: Searching for query '{}'", query);
        List<FreeCompanyDto> results = freeCompanyService.search(query);
        return ResponseEntity.ok(results);
    }
}

