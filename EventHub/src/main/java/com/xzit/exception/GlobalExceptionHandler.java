package com.xzit.exception;

import com.xzit.pojo.Result;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HandlerMethodValidationException.class)
    public Result handleValidationException(HandlerMethodValidationException e) {
        // e.getAllValidationResults() 获取所有校验结果
        // 这里的逻辑是提取第一条具体的错误提示信息（例如：用户名长度不合法）
        String msg = e.getAllValidationResults().get(0)
                .getResolvableErrors().get(0)
                .getDefaultMessage();

        return Result.error(msg != null ? msg : "参数校验失败");
    }

    @ExceptionHandler(Exception.class)
    public Result handleException(Exception e) {
        e.printStackTrace();
        // 这里的逻辑保留，但因为上面的处理，校验异常不会再进到这里
        return Result.error(StringUtils.hasLength(e.getMessage()) ? e.getMessage() : "操作失败");
    }
}
