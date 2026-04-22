package com.example.backend.controller;

// 引入请求 DTO。
import com.example.backend.dto.ChatRecordRequest;
// 引入响应 DTO。
import com.example.backend.dto.IngestResponse;
// 引入解析服务。
import com.example.backend.service.ChatRecordParseService;
// 引入参数校验注解。
import jakarta.validation.Valid;
// 引入类级校验激活注解。
import org.springframework.validation.annotation.Validated;
// 引入 POST 映射注解。
import org.springframework.web.bind.annotation.PostMapping;
// 引入请求体注解。
import org.springframework.web.bind.annotation.RequestBody;
// 引入类级路径映射注解。
import org.springframework.web.bind.annotation.RequestMapping;
// 引入 REST 控制器注解。
import org.springframework.web.bind.annotation.RestController;

// 引入 List 集合。
import java.util.List;

// 开启控制器参数校验能力。
@Validated
// 声明当前类为 REST 控制器。
@RestController
// 设置控制器基础路径。
@RequestMapping("/api/chat-records")
public class ChatRecordController {

    // 解析服务对象。
    private final ChatRecordParseService parseService;

    // 构造器注入解析服务。
    public ChatRecordController(ChatRecordParseService parseService) {
        this.parseService = parseService;
    }

    // 接收聊天记录 JSON 数组并进行初步解析。
    @PostMapping("/ingest")
    public IngestResponse ingest(@Valid @RequestBody List<@Valid ChatRecordRequest> payload) {
        // 调用服务层执行解析并返回结果。
        return parseService.parse(payload);
    }
}
