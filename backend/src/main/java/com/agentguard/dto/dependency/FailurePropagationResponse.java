
package com.agentguard.dto.dependency;

import java.util.List;
import java.util.UUID;

public record FailurePropagationResponse(

        UUID failedAgentId,
        String failedAgentName,

        UUID failedExecutionId,

        String failureStatus,

        List<AffectedAgent> affectedAgents,

        boolean requiresHumanReview

) {

    public record AffectedAgent(

            UUID agentId,
            String agentName,

            String impactLevel,

            int dependencyDistance,

            String dependencyType,

            String impactStatus

    ) {}
}
