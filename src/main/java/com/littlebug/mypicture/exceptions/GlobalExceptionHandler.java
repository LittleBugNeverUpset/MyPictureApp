package com.littlebug.mypicture.exceptions;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotPermissionException;
import com.littlebug.mypicture.common.BaseResponse;
import com.littlebug.mypicture.common.ResultUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

/**
 * 全局异常处理器
 */
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(value = NotLoginException.class)
    public BaseResponse<?> notLoginException(NotLoginException e){
        log.error("NoLoginException: ",e);
        return ResultUtils.error(ErrorCode.NOT_LOGIN_ERROR,e.getMessage());
    }
    @ExceptionHandler(NotPermissionException.class)
    public BaseResponse<?> notPermissionException(NotPermissionException e){
        log.error("NotPermissionException: ",e);
        return ResultUtils.error(ErrorCode.PERMISSION_ERROR,e.getMessage());
    }
    @ExceptionHandler(BusinessException.class)
    public BaseResponse<?> busnessException(BusinessException e){
        log.error("BusnessException: ",e);
        return ResultUtils.error(e.getCode(),e.getMessage());
    }
    @ExceptionHandler(Exception.class)
    public BaseResponse<?> exception(RuntimeException e){
        log.error("RunTimeErrorException: ",e);
        return ResultUtils.error(ErrorCode.SYSTEM_ERROR,e.getMessage());
    }
}
