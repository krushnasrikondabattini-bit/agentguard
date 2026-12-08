
package com.agentguard.dto.investigation;

import com.agentguard.enums.IncidentSeverity;
import com.agentguard.enums.IncidentStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record InvestigationIncidentResponse(

    UUID incidentId,
    String title,
    String description,
    IncidentSeverity severity,
    IncidentStatus status,
    String resolution,
    LocalDateTime createdAt,
    LocalDateTime resolvedAt

) {}
