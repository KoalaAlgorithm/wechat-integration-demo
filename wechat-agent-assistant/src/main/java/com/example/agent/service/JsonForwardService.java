package com.example.agent.service;

// 引入后端地址配置类。
import com.example.agent.config.BackendProperties;
// 引入聊天记录 DTO。
import com.example.agent.dto.ChatRecordDto;
// 引入 HTTP 响应包装类。
import org.springframework.http.ResponseEntity;
// 引入 Spring 服务注解。
import org.springframework.stereotype.Service;
// 引入 HTTP 客户端 RestTemplate。
import org.springframework.web.client.RestTemplate;

// 引入 List 集合。
import java.util.List;
// 引入 Map 集合。
import java.util.Map;

// 标记为业务服务层组件。
@Service
public class JsonForwardService {

    // 发送 HTTP 请求的客户端。
    private final RestTemplate restTemplate;
    // 后端地址配置对象。
    private final BackendProperties backendProperties;

    // 通过构造器注入依赖对象。
    public JsonForwardService(RestTemplate restTemplate, BackendProperties backendProperties) {
        // 保存 RestTemplate。
        this.restTemplate = restTemplate;
        // 保存后端配置。
        this.backendProperties = backendProperties;
    }

    // 将聊天记录列表转发到后端接口。
    public Object forward(List<ChatRecordDto> records) {
        // 向后端发送 POST 请求并接收响应。
        ResponseEntity<Object> response = restTemplate.postForEntity(
                // 目标地址：后端 ingest 接口。
                backendProperties.ingestUrl(),
                // 请求体：聊天记录数组。
                records,
                // 响应体类型：Object。
                Object.class
        );
        // 返回后端响应体。
        return response.getBody();
    }

    // 构造一组演示用样例数据。
    public List<ChatRecordDto> buildSampleData() {
        // 返回 4 条固定样例记录。
        return List.of(
                new ChatRecordDto("value1_1", "value2_1", "value3_1", "value4_1", "value5_1", "value6_1"),
                new ChatRecordDto("value1_2", "value2_2", "value3_2", "value4_2", "value5_2", "value6_2"),
                new ChatRecordDto("value1_3", "value2_3", "value3_3", "value4_3", "value5_3", "value6_3"),
                new ChatRecordDto("value1_4", "value2_4", "value3_4", "value4_4", "value5_4", "value6_4")
        );
    }

    // 返回当前配置的后端目标地址，便于排查。
    public Map<String, String> currentTarget() {
        // 以 key-value 形式返回目标 URL。
        return Map.of("targetUrl", backendProperties.ingestUrl());
    }
}
