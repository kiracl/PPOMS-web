package com.ppoms.common;

import lombok.Data;
import lombok.experimental.Accessors;

import java.io.Serializable;

/**
 * Unified Response Wrapper
 */
@Data
@Accessors(chain = true)
public class R<T> implements Serializable {
    private static final long serialVersionUID = 1L;

    private int code;
    private String msg;
    private T data;

    public static <T> R<T> ok() {
        return ok(null);
    }

    public static <T> R<T> ok(T data) {
        return new R<T>()
                .setCode(ErrorCode.SUCCESS.getCode())
                .setMsg(ErrorCode.SUCCESS.getMsg())
                .setData(data);
    }

    public static <T> R<T> fail() {
        return fail(ErrorCode.SYSTEM_ERROR);
    }

    public static <T> R<T> fail(String msg) {
        return new R<T>()
                .setCode(ErrorCode.SYSTEM_ERROR.getCode())
                .setMsg(msg);
    }

    public static <T> R<T> fail(int code, String msg) {
        return new R<T>()
                .setCode(code)
                .setMsg(msg);
    }

    public static <T> R<T> fail(ErrorCode errorCode) {
        return new R<T>()
                .setCode(errorCode.getCode())
                .setMsg(errorCode.getMsg());
    }
}
