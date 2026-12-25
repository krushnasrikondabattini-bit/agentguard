package com.agentguard.dto.replay;

import java.time.LocalDateTime;
import java.util.UUID;

public record ReplayEvidence(
        UUID evidenceId,
        UUID incidentId,
        UUID eventId,
        String evidenceType,
        String title,
        String details,
        LocalDateTime createdAt,
        String associationStatus
) {}
