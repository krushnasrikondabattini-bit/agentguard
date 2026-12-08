
package com.agentguard.dto.evidence;

import com.agentguard.enums.EvidenceType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record IncidentEvidenceRequest(

    @NotNull(message = "Incident ID is required")
    UUID incidentId,

    UUID eventId,

    @NotNull(message = "Evidence type is required")
    EvidenceType evidenceType,

    @NotBlank(message = "Evidence title is required")
    @Size(max = 200, message = "Evidence title must not exceed 200 characters")
    String title,

    @Size(max = 10000, message = "Evidence details must not exceed 10000 characters")
    String details

) {}
