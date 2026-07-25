package com.example.framework;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 应用启动类
 */
@SpringBootApplication
@MapperScan("com.example.framework.data.repository")
public class FrameworkApplication {

    public static void main(String[] args) {
        SpringApplication.run(FrameworkApplication.class, args);
        System.out.println("\n========================================");
        System.out.println("Spring Boot Framework 启动成功！");
        System.out.println("API 文档: http://localhost:8080/swagger-ui.html");
        System.out.println("健康检查: http://localhost:8080/actuator/health");
        System.out.println("========================================\n");
    }
}
