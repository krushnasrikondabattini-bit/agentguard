
package com.agentguard.dto.dependency;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record AgentDependencyRequest(

        @NotNull
        UUID sourceAgentId,

        @NotNull
        UUID targetAgentId,

        @NotBlank
        String dependencyType

) {}
