package com.littlebug.mypicture.exceptions;

import lombok.Getter;

@Getter
public enum ErrorCode {
    SUCCESS(200,"请求成功"),
    PARAMS_ERROR(4001,"参数错误"),
    NOT_LOGIN_ERROR(4011,"未登录"),
    PERMISSION_ERROR(4013,"权限不足"),
    FORBIDDEN_ERROR(4031,"资源禁止访问"),
    RESOURCE_NOT_FOUND(4041,"资源不存在"),
    SYSTEM_ERROR(5000,"系统内部异常"),
    OPERATION_ERROR(5001,"操作失败");


    private int code;
    private String message;
    ErrorCode(int code, String message) {
        this.code = code;
        this.message = message;
    }
}
