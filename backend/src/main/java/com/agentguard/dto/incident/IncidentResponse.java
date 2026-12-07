
package com.agentguard.dto.incident;

import com.agentguard.enums.IncidentSeverity;
import com.agentguard.enums.IncidentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record IncidentResponse(
    UUID incidentId,
    UUID executionId,
    UUID agentId,
    String title,
    String description,
    IncidentSeverity severity,
    IncidentStatus status,
    String resolution,
    LocalDateTime createdAt,
    LocalDateTime updatedAt,
    LocalDateTime resolvedAt
) {}
