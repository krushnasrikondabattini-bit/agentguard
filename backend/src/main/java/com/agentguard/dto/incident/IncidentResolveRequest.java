
package com.agentguard.dto.incident;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record IncidentResolveRequest(

    @NotBlank(message = "Resolution details are required")
    @Size(max = 5000, message = "Resolution must not exceed 5000 characters")
    String resolution

) {}
