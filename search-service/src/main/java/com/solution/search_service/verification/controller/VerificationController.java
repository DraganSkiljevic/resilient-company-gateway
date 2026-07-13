package com.solution.search_service.verification.controller;

import com.solution.search_service.verification.controller.dto.VerificationResponseDTO;
import com.solution.search_service.verification.service.VerificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/verifications")
@RequiredArgsConstructor
public class VerificationController {

    private final VerificationService verificationService;

    @GetMapping("/{verificationId}")
    public ResponseEntity<VerificationResponseDTO> getVerification(
            @PathVariable String verificationId) {

        VerificationResponseDTO response = verificationService.findById(verificationId);
        return ResponseEntity.ok(response);
    }
}

