package com.solution.search_service.common.exception;

public record ErrorResponse(
        String verificationId,
        String query,
        int status,
        String message
) {
}

