package com.nishul.test.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class TestController {

    @GetMapping("/api/test/health")
    public Map<String, String> health() {
        return Map.of(
            "service", "test-service",
            "status", "UP"
        );
    }
}
