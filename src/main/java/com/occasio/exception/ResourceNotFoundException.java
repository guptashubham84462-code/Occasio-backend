package com.occasio.exception;

import com.occasio.enums.ErrorCode;
import org.springframework.http.HttpStatus;

/** Used when a resource does not exist or is not visible to the caller. Same response for both, to prevent ID probing. */
public class ResourceNotFoundException extends BusinessException {

    public ResourceNotFoundException(String resourceName) {
        super(ErrorCode.NOT_FOUND, HttpStatus.NOT_FOUND, resourceName + " not found");
    }
}
