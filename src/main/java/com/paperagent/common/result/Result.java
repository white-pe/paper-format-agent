package com.paperagent.common.result;

import lombok.Data;

/**
 * 统一返回结果封装
 * 企业开发中，所有接口都要用统一格式返回，方便前端处理
 */
@Data
public class Result<T> {

    private Integer code;    // 状态码：200成功，其他失败
    private String message;  // 提示信息
    private T data;          // 返回数据

    // ===== 成功 =====
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMessage("success");
        result.setData(data);
        return result;
    }

    public static <T> Result<T> success() {
        return success(null);
    }

    // ===== 失败 =====
    public static <T> Result<T> error(String message) {
        Result<T> result = new Result<>();
        result.setCode(500);
        result.setMessage(message);
        return result;
    }

    public static <T> Result<T> error(Integer code, String message) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMessage(message);
        return result;
    }
}