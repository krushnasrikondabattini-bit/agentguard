package com.agentguard.controller;

import com.agentguard.dto.investigation.InvestigationResponse;
import com.agentguard.service.IncidentInvestigationService;

import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/incidents")
public class IncidentInvestigationController {

    private final IncidentInvestigationService investigationService;

    public IncidentInvestigationController(
            IncidentInvestigationService investigationService) {
        this.investigationService = investigationService;
    }

    @GetMapping("/{incidentId}/investigation-context")
    public InvestigationResponse getInvestigationContext(
            @PathVariable UUID incidentId) {

        return investigationService.getInvestigationContext(incidentId);
    }
}