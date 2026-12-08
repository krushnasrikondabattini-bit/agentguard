
package com.agentguard.dto.investigation;

import java.util.List;

public record InvestigationResponse(

    InvestigationIncidentResponse incident,
    InvestigationAgentResponse agent,
    InvestigationExecutionResponse execution,
    List<InvestigationTimelineResponse> timeline,
    List<InvestigationEvidenceResponse> evidence,
    String investigationStatus

) {}
