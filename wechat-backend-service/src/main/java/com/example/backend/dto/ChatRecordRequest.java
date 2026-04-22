package com.example.backend.dto;

// 引入非空字符串校验注解。
import jakarta.validation.constraints.NotBlank;

// 定义后端接收的聊天记录请求对象。
public record ChatRecordRequest(
        // key1 必填。
        @NotBlank(message = "key1 is required") String key1,
        // key2 必填。
        @NotBlank(message = "key2 is required") String key2,
        // key3 必填。
        @NotBlank(message = "key3 is required") String key3,
        // key4 必填。
        @NotBlank(message = "key4 is required") String key4,
        // key5 必填。
        @NotBlank(message = "key5 is required") String key5,
        // key6 必填。
        @NotBlank(message = "key6 is required") String key6
) {
}
