package com.shang.fish_plus.config;

import com.shang.fish_plus.common.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public Result<Object> handleException(Exception e) {
        log.error("未捕获异常", e);
        return Result.error(e.getMessage() != null ? e.getMessage() : "服务器内部错误");
    }
}
