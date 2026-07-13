package com.solution.search_service.common.exception;

import lombok.Getter;

@Getter
public class NoResultsException extends RuntimeException {
    private final String verificationId;
    private final String query;

    public NoResultsException(String message, String verificationId, String query) {
        super(message);
        this.verificationId = verificationId;
        this.query = query;
    }
}

