package com.vipers.ecommerce.presentation.exception;

import java.time.LocalDateTime;

/**
 * Standard error response for API exceptions.
 */
public record ErrorResponse(
    String message,
    int status,
    LocalDateTime timestamp
) {
    public ErrorResponse(String message, int status) {
        this(message, status, LocalDateTime.now());
    }
}
