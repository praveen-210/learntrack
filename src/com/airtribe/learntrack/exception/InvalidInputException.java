package com.airtribe.learntrack.exception;

/**
 * Thrown when the user supplies data that breaks a rule
 * (empty name, bad number, duplicate enrollment, ...).
 */
public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    public InvalidInputException(String message) {
        super(message);
    }
}
