package com.vipers.ecommerce.domain.exception;

/**
 * Exception thrown when a requested resource is not found.
 */
public final class ResourceNotFoundException extends DomainException {
    
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
