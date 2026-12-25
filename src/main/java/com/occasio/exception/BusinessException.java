package com.occasio.exception;

import com.occasio.enums.ErrorCode;
import org.springframework.http.HttpStatus;

/** Expected business rule failure. Carries a stable code and HTTP status. Message must be safe for clients. */
public class BusinessException extends RuntimeException {

    private final ErrorCode code;
    private final HttpStatus status;

    public BusinessException(ErrorCode code, HttpStatus status, String message) {
        super(message);
        this.code = code;
        this.status = status;
    }

    public ErrorCode getCode() {
        return code;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
