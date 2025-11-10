package com.littlebug.mypicture.common;

import com.littlebug.mypicture.exceptions.ErrorCode;
import lombok.Data;

/**
 * 全局响应封装
 * 响应码、全局响应封装对应的设计模式如下：
 * 1. 装饰器模式
 * 2. 工厂模式
 * 3. 模板方法模式
 * 4. 观察者模式
 * 5. 策略模式
 */
@Data
public class BaseResponse<T> {
    private int code;
    private String message;
    private T data;
    public BaseResponse(int code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }
    public BaseResponse(int code, String message) {
        this.code = code;
        this.message = message;
        this.data = null;
    }
    public BaseResponse(ErrorCode errorCode) {
        this.code = errorCode.getCode();
        this.message = errorCode.getMessage();
        this.data = null ;
    }
}
