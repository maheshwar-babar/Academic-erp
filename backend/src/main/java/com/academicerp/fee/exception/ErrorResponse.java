package com.academicerp.fee.exception;

import java.util.Map;

/** Every error returned by the API has this shape. */
public record ErrorResponse(int status, String message, Map<String, String> fieldErrors) {

    public static ErrorResponse of(int status, String message) {
        return new ErrorResponse(status, message, Map.of());
    }
}
