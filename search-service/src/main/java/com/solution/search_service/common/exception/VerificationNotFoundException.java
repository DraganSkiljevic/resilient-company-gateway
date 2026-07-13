package com.solution.search_service.common.exception;

public class VerificationNotFoundException extends RuntimeException {

    public VerificationNotFoundException(String verificationId) {
        super("Verification not found with id: " + verificationId);
    }
}

