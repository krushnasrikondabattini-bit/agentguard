
package com.agentguard.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AgentRegistrationRequest(

    @NotBlank(message = "Agent name is required")
    @Size(max = 100, message = "Agent name must not exceed 100 characters")
    String name,

    @NotBlank(message = "Framework is required")
    String framework,

    @Size(max = 500, message = "Description must not exceed 500 characters")
    String description

) {}
