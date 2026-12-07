
package com.agentguard.dto.incident;

import com.agentguard.enums.IncidentSeverity;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record IncidentCreateRequest(

    @NotNull(message = "Execution ID is required")
    java.util.UUID executionId,

    @NotBlank(message = "Incident title is required")
    @Size(max = 200, message = "Title must not exceed 200 characters")
    String title,

    @Size(max = 5000, message = "Description must not exceed 5000 characters")
    String description,

    @NotNull(message = "Incident severity is required")
    IncidentSeverity severity

) {}
