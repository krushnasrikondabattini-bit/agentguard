
package com.agentguard.dto.analysis;

import java.util.List;

public record InvestigationAnalysisResponse(

        String incidentId,

        String analysisStatus,

        String failureCategory,

        List<InvestigationFinding> findings,

        List<String> recommendations,

        boolean requiresHumanReview

) {

    public record InvestigationFinding(
            String category,
            String explanation
    ) {}
}
