
package com.agentguard.dto.incident;

import com.agentguard.enums.IncidentStatus;
import jakarta.validation.constraints.NotNull;

public record IncidentStatusRequest(

    @NotNull(message = "Incident status is required")
    IncidentStatus status

) {}
