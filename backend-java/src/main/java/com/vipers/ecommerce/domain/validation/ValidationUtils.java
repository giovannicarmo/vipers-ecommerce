package com.vipers.ecommerce.domain.validation;

import com.vipers.ecommerce.domain.exception.ValidationException;
import java.util.regex.Pattern;

/**
 * Utility class for domain validation logic.
 */
public final class ValidationUtils {
    
    private static final Pattern NAME_PATTERN = Pattern.compile("^[a-zA-Z ]+$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^([a-zA-Z0-9_\\-\\.]+)@((\\[[0-9]{1,3}\\.[0-9]{1,3}\\.[0-9]{1,3}\\.)" +
        "|(([a-zA-Z0-9\\-]+\\.)+))([a-zA-Z]{2,4}|[0-9]{1,3})(\\]?)$"
    );
    
    private ValidationUtils() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Validates a customer name.
     * @param name the name to validate
     * @throws ValidationException if the name is invalid
     */
    public static void validateName(String name) {
        if (name == null || name.isBlank() || name.length() < 3 || !isValidName(name)) {
            throw new ValidationException("Invalid name");
        }
    }
    
    /**
     * Validates an email address.
     * @param email the email to validate
     * @throws ValidationException if the email is invalid
     */
    public static void validateEmail(String email) {
        if (email == null || email.isBlank() || !isValidEmail(email)) {
            throw new ValidationException("Invalid email");
        }
    }
    
    /**
     * Checks if a name matches the valid pattern (letters and spaces only).
     */
    private static boolean isValidName(String name) {
        return NAME_PATTERN.matcher(name).matches();
    }
    
    /**
     * Checks if an email matches the valid pattern.
     */
    private static boolean isValidEmail(String email) {
        return EMAIL_PATTERN.matcher(email).matches();
    }
}
