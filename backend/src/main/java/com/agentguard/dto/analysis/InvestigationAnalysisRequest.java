
package com.agentguard.dto.analysis;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record InvestigationAnalysisRequest(

        @NotBlank
        String incidentId,

        @NotBlank
        String incidentTitle,

        @NotBlank
        String incidentDescription,

        @NotBlank
        String severity,

        @NotBlank
        String agentName,

        @NotBlank
        String framework,

        @NotBlank
        String executionStatus,

        String errorMessage,

        @NotNull
        List<@Valid InvestigationEvent> events,

        @NotNull
        List<@Valid InvestigationEvidence> evidence

) {

    public record InvestigationEvent(
            @NotBlank String eventType,
            @NotBlank String eventName,
            String eventDetails
    ) {}

    public record InvestigationEvidence(
            @NotBlank String evidenceType,
            @NotBlank String title,
            String details
    ) {}
}
