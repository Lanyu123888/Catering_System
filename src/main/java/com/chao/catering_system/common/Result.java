package com.chao.catering_system.common;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 通用返回结果类
 */
@Data
@NoArgsConstructor       // 自动生成：无参构造方法
@AllArgsConstructor    // 自动生成：全参构造方法（就是你要的三个参数的构造！）
public class Result<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    // 状态码 200成功，500失败
    private int code;

    // 返回消息
    private String msg;

    // 返回数据
    private T data;

    /**
     * 成功返回
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    /**
     * 失败返回
     */
    public static <T> Result<T> error(String msg) {
        return new Result<>(500, msg, null);
    }
}
