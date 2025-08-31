package com.example.myapp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <title>我的软件系统</title>" +
                "    <style>" +
                "        body { font-family: Arial, sans-serif; margin: 40px; background: #f0f8ff; }" +
                "        .container { max-width: 800px; margin: 0 auto; background: white; padding: 30px; border-radius: 15px; box-shadow: 0 4px 20px rgba(0,0,0,0.1); }" +
                "        h1 { color: #007bff; text-align: center; }" +
                "        .success { color: #28a745; font-weight: bold; font-size: 18px; }" +
                "        .info { background: #e9ecef; padding: 15px; border-radius: 5px; margin: 20px 0; }" +
                "        a { color: #007bff; text-decoration: none; }" +
                "        a:hover { text-decoration: underline; }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class='container'>" +
                "        <h1>🚀 我的软件系统</h1>" +
                "        <p class='success'>✅ 系统已成功运行！</p>" +
                "        <div class='info'>" +
                "            <p><strong>Java版本:</strong> 17.0.16</p>" +
                "            <p><strong>服务器时间:</strong> " + LocalDateTime.now() + "</p>" +
                "            <p><strong>访问地址:</strong> http://localhost:8080</p>" +
                "        </div>" +
                "        <p>这是一个基础的软件系统框架，后续可以在这里添加更多功能。</p>" +
                "        <hr>" +
                "        <h3>测试链接：</h3>" +
                "        <ul>" +
                "            <li><a href='/api/hello' target='_blank'>/api/hello</a> - API接口测试</li>" +
                "            <li><a href='/api/time' target='_blank'>/api/time</a> - 服务器时间</li>" +
                "            <li><a href='/api/health' target='_blank'>/api/health</a> - 系统健康检查</li>" +
                "        </ul>" +
                "    </div>" +
                "</body>" +
                "</html>";
    }

    @GetMapping("/api/hello")
    public String hello() {
        return "{\"message\": \"Hello World!\", \"status\": \"success\", \"timestamp\": \"" + LocalDateTime.now() + "\"}";
    }

    @GetMapping("/api/time")
    public String time() {
        return "{\"serverTime\": \"" + LocalDateTime.now() + "\", \"timezone\": \"UTC+8\"}";
    }

    @GetMapping("/api/health")
    public String health() {
        return "{\"status\": \"UP\", \"service\": \"myapp\", \"version\": \"1.0.0\"}";
    }
}