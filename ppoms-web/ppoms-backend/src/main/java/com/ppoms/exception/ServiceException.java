package com.ppoms.exception;

import com.ppoms.common.ErrorCode;
import lombok.Getter;

@Getter
public class ServiceException extends RuntimeException {

    private int code;
    private String msg;

    public ServiceException(ErrorCode errorCode) {
        super(errorCode.getMsg());
        this.code = errorCode.getCode();
        this.msg = errorCode.getMsg();
    }

    public ServiceException(String msg) {
        super(msg);
        this.code = ErrorCode.SYSTEM_ERROR.getCode();
        this.msg = msg;
    }

    public ServiceException(int code, String msg) {
        super(msg);
        this.code = code;
        this.msg = msg;
    }
}
