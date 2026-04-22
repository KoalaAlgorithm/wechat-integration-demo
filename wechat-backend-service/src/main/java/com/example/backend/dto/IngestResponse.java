package com.example.backend.dto;

// 引入 List 集合类型。
import java.util.List;

// 定义后端接收并解析后的统一响应对象。
public record IngestResponse(
        // 响应消息说明。
        String message,
        // 解析记录总数。
        int total,
        // 解析后的记录列表。
        List<ParsedChatRecord> parsed
) {
}
