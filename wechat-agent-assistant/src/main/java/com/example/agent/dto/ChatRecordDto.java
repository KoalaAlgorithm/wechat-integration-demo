package com.example.agent.dto;

// 引入非空字符串校验注解。
import jakarta.validation.constraints.NotBlank;

// 定义聊天记录 DTO，对应传输 JSON 的单条记录。
public record ChatRecordDto(
        // key1 不能为空。
        @NotBlank(message = "key1 must not be blank") String key1,
        // key2 不能为空。
        @NotBlank(message = "key2 must not be blank") String key2,
        // key3 不能为空。
        @NotBlank(message = "key3 must not be blank") String key3,
        // key4 不能为空。
        @NotBlank(message = "key4 must not be blank") String key4,
        // key5 不能为空。
        @NotBlank(message = "key5 must not be blank") String key5,
        // key6 不能为空。
        @NotBlank(message = "key6 must not be blank") String key6
) {
}
