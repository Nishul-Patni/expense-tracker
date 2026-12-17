package com.nishul.test.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestController {

    @Value("${spring.datasource.url}")
    private String datasourceUrl;

    @GetMapping("/api/test/health")
    public Map<String, String> health() {
        return Map.of(
            "service", "test-service",
            "status", "UP",
                "dataSourceURL", datasourceUrl
        );
    }
}
