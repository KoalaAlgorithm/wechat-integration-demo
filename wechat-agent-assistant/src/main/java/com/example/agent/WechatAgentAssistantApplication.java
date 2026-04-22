package com.example.agent;

// 引入 Spring Boot 启动入口类。
import org.springframework.boot.SpringApplication;
// 引入 Spring Boot 自动配置注解。
import org.springframework.boot.autoconfigure.SpringBootApplication;
// 引入启用配置属性绑定的注解。
import org.springframework.boot.context.properties.EnableConfigurationProperties;
// 引入 Bean 注解，用于注册对象到容器。
import org.springframework.context.annotation.Bean;
// 引入 RestTemplate，用于发送 HTTP 请求。
import org.springframework.web.client.RestTemplate;
// 引入后端配置属性类。
import com.example.agent.config.BackendProperties;

// 标记当前类为 Spring Boot 启动类。
@SpringBootApplication
// 启用 BackendProperties 的配置绑定能力。
@EnableConfigurationProperties(BackendProperties.class)
public class WechatAgentAssistantApplication {

    // Java 程序主入口。
    public static void main(String[] args) {
        // 启动 Spring Boot 应用。
        SpringApplication.run(WechatAgentAssistantApplication.class, args);
    }

    // 向 Spring 容器注册 RestTemplate Bean。
    @Bean
    public RestTemplate restTemplate() {
        // 返回一个默认的 RestTemplate 实例。
        return new RestTemplate();
    }
}
