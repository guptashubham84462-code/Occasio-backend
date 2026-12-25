package com.occasio.enums;

/** Stable machine-readable error codes returned to the frontend. */
public enum ErrorCode {
    VALIDATION_FAILED,
    UNAUTHORIZED,
    FORBIDDEN,
    NOT_FOUND,
    CONFLICT,
    EMAIL_NOT_VERIFIED,
    RATE_LIMITED,
    INTERNAL_ERROR
}
