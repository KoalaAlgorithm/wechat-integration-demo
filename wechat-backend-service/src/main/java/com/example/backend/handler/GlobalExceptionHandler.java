package com.example.backend.handler;

// 引入 HTTP 状态码枚举。
import org.springframework.http.HttpStatus;
// 引入 HTTP 响应实体类型。
import org.springframework.http.ResponseEntity;
// 引入参数校验异常类型。
import org.springframework.web.bind.MethodArgumentNotValidException;
// 引入异常处理方法注解。
import org.springframework.web.bind.annotation.ExceptionHandler;
// 引入全局 REST 异常处理注解。
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 引入 HashMap 实现。
import java.util.HashMap;
// 引入 Map 接口。
import java.util.Map;

// 声明全局异常处理器。
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 捕获参数校验异常并统一返回错误信息。
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {
        // 创建返回结果容器。
        Map<String, Object> result = new HashMap<>();
        // 填充总体错误消息。
        result.put("message", "validation failed");
        // 填充错误数量。
        result.put("errorCount", ex.getBindingResult().getErrorCount());
        // 填充每个字段的错误明细。
        result.put(
                "details",
                ex.getBindingResult().getFieldErrors().stream()
                        // 将字段名和错误消息拼接成可读文本。
                        .map(err -> err.getField() + ": " + err.getDefaultMessage())
                        .toList()
        );
        // 返回 400 状态码及错误内容。
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
    }
}
