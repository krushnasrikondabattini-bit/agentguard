
package com.agentguard.controller;

import com.agentguard.dto.analysis.InvestigationAnalysisResponse;
import com.agentguard.service.IncidentAnalysisOrchestrationService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/incidents")
public class IncidentAnalysisController {

    private final IncidentAnalysisOrchestrationService orchestrationService;

    public IncidentAnalysisController(
            IncidentAnalysisOrchestrationService orchestrationService) {

        this.orchestrationService = orchestrationService;
    }

    @PostMapping("/{incidentId}/analyze")
    public ResponseEntity<InvestigationAnalysisResponse> analyzeIncident(
            @PathVariable UUID incidentId) {

        InvestigationAnalysisResponse response =
                orchestrationService.analyzeIncident(incidentId);

        return ResponseEntity.ok(response);
    }
}
