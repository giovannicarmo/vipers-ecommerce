package com.vipers.ecommerce.domain.exception;

/**
 * Base sealed class for all domain exceptions.
 * Uses Java 25 sealed classes for controlled exception hierarchy.
 */
public sealed class DomainException extends RuntimeException
        permits ValidationException, BusinessException, ResourceNotFoundException {
    
    public DomainException(String message) {
        super(message);
    }
    
    public DomainException(String message, Throwable cause) {
        super(message, cause);
    }
}
