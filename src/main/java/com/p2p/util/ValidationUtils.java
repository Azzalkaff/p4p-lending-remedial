package com.p2p.util;

public class ValidationUtils {
    
    private ValidationUtils() {
        // Prevent instantiation
    }

    public static void validateStringNotBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be null or empty");
        }
    }

    public static void validateEmail(String email) {
        validateStringNotBlank(email, "Email");
        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format");
        }
    }
}
