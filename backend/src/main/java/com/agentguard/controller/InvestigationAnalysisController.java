
package com.agentguard.controller;

import com.agentguard.dto.analysis.InvestigationAnalysisRequest;
import com.agentguard.dto.analysis.InvestigationAnalysisResponse;
import com.agentguard.service.InvestigationAnalysisService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/analysis")
public class InvestigationAnalysisController {

    private final InvestigationAnalysisService analysisService;

    public InvestigationAnalysisController(
            InvestigationAnalysisService analysisService
    ) {
        this.analysisService = analysisService;
    }

    @PostMapping("/investigate")
    public ResponseEntity<InvestigationAnalysisResponse> investigate(
            @Valid @RequestBody InvestigationAnalysisRequest request
    ) {

        InvestigationAnalysisResponse response =
                analysisService.analyzeIncident(request);

        return ResponseEntity.ok(response);
    }
}
