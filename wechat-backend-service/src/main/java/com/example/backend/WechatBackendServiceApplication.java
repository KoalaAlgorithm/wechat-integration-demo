package com.example.backend;

// 引入服务发现注解，用于注册到 Nacos。
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
// 引入 Spring Boot 启动类。
import org.springframework.boot.SpringApplication;
// 引入 Spring Boot 自动配置注解。
import org.springframework.boot.autoconfigure.SpringBootApplication;
// 引入 Redis 自动配置类（用于排除）。
import org.springframework.boot.autoconfigure.data.redis.RedisAutoConfiguration;
// 引入数据源自动配置类（用于排除）。
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

// 声明为 Spring Boot 应用，并排除暂未使用的自动配置。
@SpringBootApplication(exclude = {
        DataSourceAutoConfiguration.class,
        RedisAutoConfiguration.class
})
// 启用服务发现能力，支持注册到 Nacos。
@EnableDiscoveryClient
public class WechatBackendServiceApplication {

    // Java 程序主入口。
    public static void main(String[] args) {
        // 启动后端服务应用。
        SpringApplication.run(WechatBackendServiceApplication.class, args);
    }
}
