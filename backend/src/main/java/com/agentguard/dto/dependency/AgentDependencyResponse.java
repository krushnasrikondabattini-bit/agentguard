
package com.agentguard.dto.dependency;

import java.time.LocalDateTime;
import java.util.UUID;

public record AgentDependencyResponse(

        UUID dependencyId,

        UUID sourceAgentId,
        String sourceAgentName,

        UUID targetAgentId,
        String targetAgentName,

        String dependencyType,

        LocalDateTime createdAt

) {}
