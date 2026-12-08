
package com.agentguard.dto.evidence;

import com.agentguard.enums.EvidenceType;

import java.time.LocalDateTime;
import java.util.UUID;

public record IncidentEvidenceResponse(

    UUID evidenceId,
    UUID incidentId,
    UUID eventId,
    EvidenceType evidenceType,
    String title,
    String details,
    LocalDateTime createdAt

) {}
