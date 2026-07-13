package com.solution.search_service.common.exception;

import lombok.Getter;

@Getter
public class ProvidersUnavailableException extends RuntimeException {

    private final String verificationId;
    private final String query;

    public ProvidersUnavailableException(String message,  String verificationId, String query) {
        super(message);
        this.verificationId = verificationId;
        this.query = query;
    }
}

