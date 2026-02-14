package com.ppoms.exception;

import com.ppoms.common.ErrorCode;
import com.ppoms.common.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ServiceException.class)
    public R<?> handleServiceException(ServiceException e) {
        log.error("ServiceException: code={}, msg={}", e.getCode(), e.getMsg());
        return R.fail(e.getCode(), e.getMsg());
    }

    @ExceptionHandler(BindException.class)
    public R<?> handleBindException(BindException e) {
        log.error("BindException: {}", e.getMessage());
        return R.fail(ErrorCode.PARAM_ERROR.getCode(), e.getAllErrors().get(0).getDefaultMessage());
    }

    @ExceptionHandler(Exception.class)
    public R<?> handleException(Exception e) {
        log.error("System Error", e);
        return R.fail(ErrorCode.SYSTEM_ERROR.getCode(), "Internal System Error: " + e.getMessage());
    }
}
