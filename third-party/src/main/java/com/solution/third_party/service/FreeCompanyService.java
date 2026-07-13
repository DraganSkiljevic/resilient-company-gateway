package com.solution.third_party.service;

import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;
import com.solution.third_party.dto.FreeCompanyDto;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class FreeCompanyService {

    private final ObjectMapper objectMapper;
    private List<FreeCompanyDto> companies;

    @PostConstruct
    public void init() throws IOException {
        InputStream inputStream = new ClassPathResource("free_service_companies.json").getInputStream();
        companies = objectMapper.readValue(inputStream, new TypeReference<>() {});
        log.info("Loaded {} free service companies", companies.size());
    }

    public List<FreeCompanyDto> search(String query) {
        return companies.stream()
                .filter(c -> c.getCin().contains(query))
                .toList();
    }
}


