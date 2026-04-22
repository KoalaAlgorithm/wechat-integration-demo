package com.example.agent.config;

// 引入配置属性绑定注解。
import org.springframework.boot.context.properties.ConfigurationProperties;

// 指定读取配置前缀为 backend。
@ConfigurationProperties(prefix = "backend")
public class BackendProperties {

    // 后端服务基础地址，例如 http://localhost:8081。
    private String baseUrl = "http://localhost:8081";
    // 后端接收接口路径。
    private String ingestPath = "/api/chat-records/ingest";

    // 获取后端基础地址。
    public String getBaseUrl() {
        return baseUrl;
    }

    // 设置后端基础地址。
    public void setBaseUrl(String baseUrl) {
        this.baseUrl = baseUrl;
    }

    // 获取后端接收路径。
    public String getIngestPath() {
        return ingestPath;
    }

    // 设置后端接收路径。
    public void setIngestPath(String ingestPath) {
        this.ingestPath = ingestPath;
    }

    // 拼接得到完整接收地址。
    public String ingestUrl() {
        return baseUrl + ingestPath;
    }
}
