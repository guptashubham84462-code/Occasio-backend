package com.occasio.dto.common;

import java.util.Map;

/** Standard error body: { message, code, errors }. errors maps field name to message. */
public record ApiErrorResponse(String message, String code, Map<String, String> errors) {
}
