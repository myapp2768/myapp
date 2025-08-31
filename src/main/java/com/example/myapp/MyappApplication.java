package com.example.myapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MyappApplication {

    public static void main(String[] args) {
        System.out.println("🚀 开始启动Spring Boot应用...");
        SpringApplication.run(MyappApplication.class, args);
        System.out.println("✅ 应用启动完成！请在浏览器访问: http://localhost:8080");
    }
}
