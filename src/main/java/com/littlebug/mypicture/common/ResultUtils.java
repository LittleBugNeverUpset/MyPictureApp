package com.littlebug.mypicture.common;

import com.littlebug.mypicture.exceptions.ErrorCode;

/**
 * 响应工具类
 * 1 成功 + 3失败（对应ErrorResponse的三种构造）
 */
public class ResultUtils {
    /**
     * 成功,
     * @param data 数据
     * @param <T>  数据类型
     * @return 响应
     */
    public static <T> BaseResponse<T> success(T data){
        return new BaseResponse<>(ErrorCode.SUCCESS.getCode(),ErrorCode.SUCCESS.getMessage(),data);
    }
    /**
     * 失败， <T> 和 <?> 的区别在于泛型是否需要在方法中已知
     * @param code    错误码
     * @param message 错误信息
     * @return 响应
     */
    public static  BaseResponse<?> error(int code, String message) {
        return new BaseResponse<>(code,message,null);
    }
    /**
     * 失败
     * @param errorCode 错误码
     * @return 响应
     */
    public static BaseResponse<?> error(ErrorCode errorCode) {
        return new BaseResponse<>(errorCode.getCode(),errorCode.getMessage(),null);
    }
    /**
     * 失败
     * @param errorCode 错误码
     * @param message
     * @return 响应
     */
    public static BaseResponse<?> error(ErrorCode errorCode,String message) {
        return new BaseResponse<>(errorCode.getCode(),message,null);
    }

}
