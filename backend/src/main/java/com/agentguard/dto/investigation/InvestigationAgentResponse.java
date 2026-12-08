
package com.agentguard.dto.investigation;

import java.util.UUID;

public record InvestigationAgentResponse(

    UUID agentId,
    String name,
    String framework,
    String description,
    String status

) {}
