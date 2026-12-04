package com.agentguard.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record AgentRegistrationResponse(
    UUID agentId,
    String name,
    String framework,
    String description,
    String status,
    LocalDateTime createdAt
) {}