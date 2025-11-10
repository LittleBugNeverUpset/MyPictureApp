package com.littlebug.mypicture.exceptions;

/**
 * 异常处理工具
 * 统一工具重载throwIf方法，根据传入的不同异常做出不同反应
 */
public class ThrowUtils {
    /** 条件成立抛出异常
     *
     * @param condition
     * @param runtimeException
     */
    public static void throwIf(boolean condition, RuntimeException runtimeException) {
        if (condition) {
            throw  runtimeException;
        }
    }
    /** 条件成立抛出异常
     *
     * @param condition
     * @param errorCode
     */
    public static void throwIf(boolean condition,ErrorCode errorCode) {
        throwIf(condition, new BusinessException(errorCode));
    }

    /**
     * 条件成立则抛异常
     *
     * @param condition 条件
     * @param errorCode 错误码
     * @param message 错误信息
     */
    public static void throwIf(boolean condition, ErrorCode errorCode,String message) {
        throwIf(condition, new BusinessException(errorCode,message));
    }


}
