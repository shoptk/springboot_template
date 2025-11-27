package org.example.gd.common;


import cn.dev33.satoken.util.SaResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
@Slf4j
public class MyExceptionHandler {

    @ExceptionHandler(value = GlobalException.class)
    public SaResult handleGlobalException(GlobalException e) {
        log.error("全局异常: {}", e.getMessage(), e);
        return SaResult.error(e.getMessage());
    }

    @ExceptionHandler(value = Exception.class)
    public SaResult handleException(Exception e) {
        log.error("{}", e.getMessage(), e);
        return SaResult.error(e.getMessage());
    }

}
