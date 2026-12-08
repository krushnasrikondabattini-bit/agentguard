
package com.agentguard.dto.investigation;

import com.agentguard.enums.EvidenceType;

import java.time.LocalDateTime;
import java.util.UUID;

public record InvestigationEvidenceResponse(

    UUID evidenceId,
    UUID eventId,
    EvidenceType evidenceType,
    String title,
    String details,
    LocalDateTime createdAt

) {}
