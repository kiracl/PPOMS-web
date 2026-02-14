package com.ppoms.common;

import lombok.AllArgsConstructor;
import lombok.Getter;

/**
 * Error Code Enum
 */
@Getter
@AllArgsConstructor
public enum ErrorCode {
    SUCCESS(200, "Success"),
    SYSTEM_ERROR(500, "System Error"),
    PARAM_ERROR(400, "Parameter Error"),
    UNAUTHORIZED(401, "Unauthorized"),
    FORBIDDEN(403, "Forbidden"),
    NOT_FOUND(404, "Not Found");

    private final int code;
    private final String msg;
}
