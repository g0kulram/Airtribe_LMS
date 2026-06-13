package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

public class InputValidator {

    private InputValidator() {}

    public static void validateString(String input, String fieldName) {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be blank or null.");
        }
    }

    public static void validateEmail(String email) {
        validateString(email, "Email");
        if (!email.contains("@") || !email.contains(".")) {
            throw new InvalidInputException("Provided email format is invalid.");
        }
    }

    public static void validatePositiveNumber(int number, String fieldName) {
        if (number <= 0) {
            throw new InvalidInputException(fieldName + " must be a positive number greater than zero.");
        }
    }
}