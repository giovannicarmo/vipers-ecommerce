package com.vipers.ecommerce.domain.exception;

/**
 * Exception thrown when domain validation fails.
 */
public final class ValidationException extends DomainException {
    
    public ValidationException(String message) {
        super(message);
    }
}
