package com.littlebug.mypicture;

import com.littlebug.mypicture.common.BaseResponse;
import com.littlebug.mypicture.common.ResultUtils;
import com.littlebug.mypicture.exceptions.BusinessException;
import com.littlebug.mypicture.exceptions.ErrorCode;
import com.littlebug.mypicture.exceptions.GlobalExceptionHandler;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;


@Slf4j
public class ExceptionTest {
    /**
     *
     * 测试各种ResultUtils的各种构造方法
     * 1 成功 + 3 失败
     */
    @Test
    public void test01() { // 这几个接口已被封装至ThrowUtils
        BaseResponse<?> successResponse =ResultUtils.success(null);
        log.info("成功响应0{}",successResponse);
        BaseResponse<?> filedResponse1 = ResultUtils.error(ErrorCode.PARAMS_ERROR);
        log.info("失败响应1{}",filedResponse1);
        BaseResponse<?> filedResponse2 = ResultUtils.error(ErrorCode.PARAMS_ERROR,"失败响应2");
        log.info("失败响应2{}",filedResponse2);
        BaseResponse<?> filedResponse3 = ResultUtils.error(5003,"失败案例3");
        log.info("失败响应3{}",filedResponse3);
    }

    /**
     *
     */
    @Test
    public void test02() {
        GlobalExceptionHandler  globalExceptionHandler = new GlobalExceptionHandler();
        BusinessException businessException = new BusinessException(ErrorCode.PARAMS_ERROR);
        BaseResponse<?> successResponse = globalExceptionHandler.busnessException(businessException);
    }
}
