package com.vipers.ecommerce.domain.exception;

/**
 * Exception thrown when business rules are violated.
 */
public final class BusinessException extends DomainException {
    
    public BusinessException(String message) {
        super(message);
    }
}
