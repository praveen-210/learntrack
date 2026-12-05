package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Small, reusable checks for text typed by the user.
 */
public final class InputValidator {

    private InputValidator() {
    }

    public static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }

    /** Returns the trimmed value, or throws if it is empty. */
    public static String requireNonBlank(String value, String fieldName) throws InvalidInputException {
        if (isBlank(value)) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    /** A deliberately simple check: something@something.something, no spaces. */
    public static boolean isValidEmail(String email) {
        if (isBlank(email)) {
            return false;
        }
        String trimmed = email.trim();
        int at = trimmed.indexOf('@');
        int lastDot = trimmed.lastIndexOf('.');
        return at > 0
                && lastDot > at + 1
                && lastDot < trimmed.length() - 1
                && trimmed.indexOf(' ') < 0;
    }

    /** Email is optional: blank becomes "", anything else must look like an email. */
    public static String validateOptionalEmail(String email) throws InvalidInputException {
        if (isBlank(email)) {
            return "";
        }
        if (!isValidEmail(email)) {
            throw new InvalidInputException("'" + email.trim() + "' is not a valid email address.");
        }
        return email.trim();
    }

    public static int parseInt(String text, String fieldName) throws InvalidInputException {
        if (text == null) {
            throw new InvalidInputException(fieldName + " must be a whole number.");
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException(
                    fieldName + " must be a whole number, but you entered '" + text.trim() + "'.");
        }
    }

    public static int requirePositive(int value, String fieldName) throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than zero.");
        }
        return value;
    }
}
