package com.example.springboot_cicd_demo;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CicdDemoController {

    @GetMapping("/health")
    public Map<String, Object> health() {

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("status", "UP");
        response.put("application", "springboot-cicd-demo");
        response.put("timestamp", LocalDateTime.now());

        return response;
    }

    @GetMapping("/welcome")
    public Map<String, Object> welcome() {

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("message", "Welcome to Spring Boot CI/CD Demo");
        response.put("javaVersion", System.getProperty("java.version"));
        response.put("serverTime", LocalDateTime.now());

        return response;
    }
}