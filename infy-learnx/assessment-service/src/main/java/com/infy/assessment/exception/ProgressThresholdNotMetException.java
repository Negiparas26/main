package com.infy.assessment.exception;

public class ProgressThresholdNotMetException extends RuntimeException {
    public ProgressThresholdNotMetException(String message) {
        super(message);
    }
}
