package com.agentguard.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class HealthController {

    @GetMapping("/api/v1/health")
    public Map<String, String> health() {
        return Map.of(
            "application", "AgentGuard",
            "status", "UP",
            "message", "AgentGuard backend is running"
        );
    }
}