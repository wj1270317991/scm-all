package com.platform.order.common.core.entity;

import lombok.Data;

/**
 * com.platform.common.core.entity
 * User: wangjun
 * Date: 2025/9/11 - 16:06
 * Description:
 */
@Data
public class Result<T> {
    private int code;
    private String msg;
    private T data;


    public static <T> Result<T> success() {
        Result<T> result = new Result<>();
        result.code = 200;
        result.msg = "success";
        return result;
    }

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.code = 200;
        result.msg = "success";
        result.data = data;
        return result;
    }

    public static <T> Result<T> error(String msg) {
        Result<T> result = new Result<>();
        result.code = 500;
        result.msg = msg;
        return result;
    }
}
