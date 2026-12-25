package com.agentguard.service;

import com.agentguard.dto.replay.ExecutionReplayResponse;
import com.agentguard.dto.replay.ReplayEvidence;
import com.agentguard.dto.replay.ReplayTimelineEvent;
import com.agentguard.enums.ExecutionEventType;
import com.agentguard.enums.ExecutionStatus;
import com.agentguard.model.AgentExecution;
import com.agentguard.model.ExecutionEvent;
import com.agentguard.model.Incident;
import com.agentguard.model.IncidentEvidence;
import com.agentguard.repository.AgentExecutionRepository;
import com.agentguard.repository.ExecutionEventRepository;
import com.agentguard.repository.IncidentEvidenceRepository;
import com.agentguard.repository.IncidentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ExecutionReplayService {

    private final AgentExecutionRepository executionRepository;
    private final ExecutionEventRepository eventRepository;
    private final IncidentRepository incidentRepository;
    private final IncidentEvidenceRepository evidenceRepository;

    public ExecutionReplayService(
            AgentExecutionRepository executionRepository,
            ExecutionEventRepository eventRepository,
            IncidentRepository incidentRepository,
            IncidentEvidenceRepository evidenceRepository) {

        this.executionRepository = executionRepository;
        this.eventRepository = eventRepository;
        this.incidentRepository = incidentRepository;
        this.evidenceRepository = evidenceRepository;
    }

    @Transactional(readOnly = true)
    public ExecutionReplayResponse replayExecution(UUID executionId) {

        AgentExecution execution = executionRepository.findById(executionId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Execution not found: " + executionId));

        List<ExecutionEvent> events =
                eventRepository
                        .findByExecution_ExecutionIdOrderByOccurredAtAsc(
                                executionId);

        List<IncidentEvidence> incidentEvidence = incidentRepository
                .findByExecution_ExecutionId(executionId)
                .map(incident ->
                        evidenceRepository.findByIncident_IncidentId(
                                incident.getIncidentId()))
                .orElse(List.of());

        Map<UUID, List<ReplayEvidence>> evidenceByEvent =
                new HashMap<>();

        List<ReplayEvidence> unlinkedEvidence = new ArrayList<>();

        for (IncidentEvidence evidence : incidentEvidence) {

            UUID eventId = evidence.getEvent() != null
                    ? evidence.getEvent().getEventId()
                    : null;

            String associationStatus;

            if (eventId == null) {
                associationStatus = "NOT_LINKED_TO_EVENT";

                unlinkedEvidence.add(convertEvidence(
                        evidence, associationStatus));
                continue;
            }

            boolean belongsToCurrentExecution =
                    evidence.getEvent().getExecution()
                            .getExecutionId().equals(executionId);

            if (!belongsToCurrentExecution) {
                associationStatus = "EVENT_OUTSIDE_REPLAY";

                unlinkedEvidence.add(convertEvidence(
                        evidence, associationStatus));
                continue;
            }

            associationStatus = "LINKED_TO_REPLAY_EVENT";

            evidenceByEvent.computeIfAbsent(
                    eventId, key -> new ArrayList<>()
            ).add(convertEvidence(evidence, associationStatus));
        }

        List<ReplayTimelineEvent> timeline = events.stream()
                .map(event -> new ReplayTimelineEvent(
                        event.getEventId(),
                        event.getEventType(),
                        event.getEventName(),
                        event.getEventDetails(),
                        event.getOccurredAt(),
                        evidenceByEvent.getOrDefault(
                                event.getEventId(), List.of())
                ))
                .toList();

        ReplayTimelineEvent failurePoint = timeline.stream()
                .filter(event ->
                        event.eventType() == ExecutionEventType.TOOL_FAILED
                        || event.eventType()
                                == ExecutionEventType.EXECUTION_FAILED)
                .findFirst()
                .orElse(null);

        String replayStatus =
                execution.getStatus() == ExecutionStatus.RUNNING
                        ? "PARTIAL"
                        : "COMPLETE";

        boolean requiresHumanReview =
                execution.getStatus() == ExecutionStatus.FAILED;

        return new ExecutionReplayResponse(
                execution.getExecutionId(),
                execution.getAgent().getAgentId(),
                execution.getAgent().getName(),
                execution.getStatus(),
                execution.getInputData(),
                execution.getOutputData(),
                execution.getErrorMessage(),
                execution.getStartedAt(),
                execution.getCompletedAt(),
                execution.getDurationMs(),
                timeline,
                List.copyOf(unlinkedEvidence),
                failurePoint,
                timeline.size(),
                replayStatus,
                requiresHumanReview
        );
    }

    private ReplayEvidence convertEvidence(
            IncidentEvidence evidence,
            String associationStatus) {

        return new ReplayEvidence(
                evidence.getEvidenceId(),
                evidence.getIncident().getIncidentId(),
                evidence.getEvent() != null
                        ? evidence.getEvent().getEventId()
                        : null,
                evidence.getEvidenceType().name(),
                evidence.getTitle(),
                evidence.getDetails(),
                evidence.getCreatedAt(),
                associationStatus
        );
    }
}
