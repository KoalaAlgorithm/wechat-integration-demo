package com.example.backend.dto;

// 定义后端初步解析后的聊天记录对象。
public record ParsedChatRecord(
        // 发送人 ID（由 key1 映射而来）。
        String senderId,
        // 发送人名称（由 key2 映射而来）。
        String senderName,
        // 消息类型（由 key3 映射而来）。
        String messageType,
        // 消息内容（由 key4 映射而来）。
        String content,
        // 消息时间（由 key5 映射而来）。
        String messageTime,
        // 群 ID（由 key6 映射而来）。
        String groupId
) {
}
