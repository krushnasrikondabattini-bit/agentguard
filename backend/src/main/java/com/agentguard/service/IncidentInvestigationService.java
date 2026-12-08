package com.agentguard.service;

import com.agentguard.dto.investigation.*;
import com.agentguard.model.*;
import com.agentguard.repository.*;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class IncidentInvestigationService {

    private final IncidentRepository incidentRepository;
    private final ExecutionEventRepository eventRepository;
    private final IncidentEvidenceRepository evidenceRepository;

    public IncidentInvestigationService(
            IncidentRepository incidentRepository,
            ExecutionEventRepository eventRepository,
            IncidentEvidenceRepository evidenceRepository) {

        this.incidentRepository = incidentRepository;
        this.eventRepository = eventRepository;
        this.evidenceRepository = evidenceRepository;
    }

    @Transactional(readOnly = true)
    public InvestigationResponse getInvestigationContext(UUID incidentId) {

        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() ->
                        new IllegalArgumentException("Incident not found: " + incidentId));

        Agent agent = incident.getAgent();
        AgentExecution execution = incident.getExecution();

        InvestigationIncidentResponse incidentResponse =
                new InvestigationIncidentResponse(
                        incident.getIncidentId(),
                        incident.getTitle(),
                        incident.getDescription(),
                        incident.getSeverity(),
                        incident.getStatus(),
                        incident.getResolution(),
                        incident.getCreatedAt(),
                        incident.getResolvedAt()
                );

        InvestigationAgentResponse agentResponse =
                new InvestigationAgentResponse(
                        agent.getAgentId(),
                        agent.getName(),
                        agent.getFramework(),
                        agent.getDescription(),
                        String.valueOf(agent.getStatus())
                );

        InvestigationExecutionResponse executionResponse =
                new InvestigationExecutionResponse(
                        execution.getExecutionId(),
                        execution.getStatus(),
                        execution.getInputData(),
                        execution.getOutputData(),
                        execution.getErrorMessage(),
                        execution.getStartedAt(),
                        execution.getCompletedAt(),
                        execution.getDurationMs()
                );

        List<InvestigationTimelineResponse> timeline =
                eventRepository
                        .findByExecution_ExecutionIdOrderByOccurredAtAsc(
                                execution.getExecutionId())
                        .stream()
                        .map(event -> new InvestigationTimelineResponse(
                                event.getEventId(),
                                event.getEventType(),
                                event.getEventName(),
                                event.getEventDetails(),
                                event.getOccurredAt()
                        ))
                        .toList();

        List<InvestigationEvidenceResponse> evidence =
                evidenceRepository.findByIncident_IncidentId(incidentId)
                        .stream()
                        .map(item -> new InvestigationEvidenceResponse(
                                item.getEvidenceId(),
                                item.getEvent() == null
                                        ? null
                                        : item.getEvent().getEventId(),
                                item.getEvidenceType(),
                                item.getTitle(),
                                item.getDetails(),
                                item.getCreatedAt()
                        ))
                        .toList();

        String investigationStatus =
                !timeline.isEmpty() && !evidence.isEmpty()
                        ? "READY_FOR_ANALYSIS"
                        : "INCOMPLETE_EVIDENCE";

        return new InvestigationResponse(
                incidentResponse,
                agentResponse,
                executionResponse,
                timeline,
                evidence,
                investigationStatus
        );
    }
}