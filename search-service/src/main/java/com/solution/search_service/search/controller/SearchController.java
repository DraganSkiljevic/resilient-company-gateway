package com.solution.search_service.search.controller;

import com.solution.search_service.common.domain.SearchOutcome;
import com.solution.search_service.search.controller.dto.SearchResponseDTO;
import com.solution.search_service.search.controller.mapper.SearchOutcomeMapper;
import com.solution.search_service.search.service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class SearchController {

    private final SearchService searchService;
    private final SearchOutcomeMapper searchOutcomeMapper;

    @GetMapping("/backend-service")
    public ResponseEntity<SearchResponseDTO> search(
            @RequestParam String verificationId,
            @RequestParam String query) {

        SearchOutcome outcome = searchService.search(verificationId, query);

        SearchResponseDTO response = SearchResponseDTO.builder()
                .verificationId(verificationId)
                .query(query)
                .result(searchOutcomeMapper.toResult(outcome))
                .build();

        return ResponseEntity.ok(response);
    }
}

