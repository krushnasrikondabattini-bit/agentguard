
package com.agentguard.service;

import com.agentguard.dto.analysis.InvestigationAnalysisRequest;
import com.agentguard.dto.analysis.InvestigationAnalysisResponse;
import com.agentguard.dto.investigation.InvestigationResponse;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
public class IncidentAnalysisOrchestrationService {

    private final IncidentInvestigationService investigationService;
    private final InvestigationAnalysisService analysisService;

    public IncidentAnalysisOrchestrationService(
            IncidentInvestigationService investigationService,
            InvestigationAnalysisService analysisService) {

        this.investigationService = investigationService;
        this.analysisService = analysisService;
    }

    @Transactional(readOnly = true)
    public InvestigationAnalysisResponse analyzeIncident(UUID incidentId) {

        // 1. Retrieve actual incident context from PostgreSQL
        InvestigationResponse context =
                investigationService.getInvestigationContext(incidentId);

        // 2. Convert database timeline events into AI request events
        var events = context.timeline().stream()
                .map(event ->
                        new InvestigationAnalysisRequest.InvestigationEvent(
                                String.valueOf(event.eventType()),
                                event.eventName(),
                                event.eventDetails()
                        ))
                .toList();

        // 3. Convert database evidence into AI request evidence
        var evidence = context.evidence().stream()
                .map(item ->
                        new InvestigationAnalysisRequest.InvestigationEvidence(
                                String.valueOf(item.evidenceType()),
                                item.title(),
                                item.details()
                        ))
                .toList();

        // 4. Build the request expected by the Python AI service
        InvestigationAnalysisRequest request =
                new InvestigationAnalysisRequest(
                        context.incident().incidentId().toString(),
                        context.incident().title(),
                        valueOrDefault(
                                context.incident().description(),
                                "No incident description provided."
                        ),
                        String.valueOf(context.incident().severity()),
                        context.agent().name(),
                        valueOrDefault(context.agent().framework(), "UNKNOWN"),
                        String.valueOf(context.execution().status()),
                        context.execution().errorMessage(),
                        events,
                        evidence
                );

        // 5. Send the real database context to Python + LangGraph
        return analysisService.analyzeIncident(request);
    }

    private String valueOrDefault(String value, String fallback) {
        return value == null || value.isBlank() ? fallback : value;
    }
}
