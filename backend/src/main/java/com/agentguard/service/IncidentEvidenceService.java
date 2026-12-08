
package com.agentguard.service;

import com.agentguard.dto.evidence.IncidentEvidenceRequest;
import com.agentguard.model.ExecutionEvent;
import com.agentguard.model.Incident;
import com.agentguard.model.IncidentEvidence;
import com.agentguard.repository.ExecutionEventRepository;
import com.agentguard.repository.IncidentEvidenceRepository;
import com.agentguard.repository.IncidentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class IncidentEvidenceService {

    private final IncidentEvidenceRepository evidenceRepository;
    private final IncidentRepository incidentRepository;
    private final ExecutionEventRepository eventRepository;

    public IncidentEvidenceService(
            IncidentEvidenceRepository evidenceRepository,
            IncidentRepository incidentRepository,
            ExecutionEventRepository eventRepository) {

        this.evidenceRepository = evidenceRepository;
        this.incidentRepository = incidentRepository;
        this.eventRepository = eventRepository;
    }

    @Transactional
    public IncidentEvidence addEvidence(IncidentEvidenceRequest request) {

        Incident incident = incidentRepository
            .findById(request.incidentId())
            .orElseThrow(() -> new IllegalArgumentException(
                "Incident not found: " + request.incidentId()));

        IncidentEvidence evidence = new IncidentEvidence();
        evidence.setIncident(incident);
        evidence.setEvidenceType(request.evidenceType());
        evidence.setTitle(request.title());
        evidence.setDetails(request.details());

        if (request.eventId() != null) {
            ExecutionEvent event = eventRepository
                .findById(request.eventId())
                .orElseThrow(() -> new IllegalArgumentException(
                    "Execution event not found: " + request.eventId()));

            if (!event.getExecution().getAgent()
                    .getAgentId().equals(incident.getAgent().getAgentId())) {
                throw new IllegalArgumentException(
                    "Execution event does not belong to the incident's agent");
            }

            evidence.setEvent(event);
        }

        return evidenceRepository.save(evidence);
    }

    @Transactional(readOnly = true)
    public List<IncidentEvidence> getIncidentEvidence(UUID incidentId) {

        if (!incidentRepository.existsById(incidentId)) {
            throw new IllegalArgumentException(
                "Incident not found: " + incidentId);
        }

        return evidenceRepository
            .findByIncident_IncidentId(incidentId);
    }

    @Transactional(readOnly = true)
    public IncidentEvidence getEvidenceById(UUID evidenceId) {

        return evidenceRepository.findById(evidenceId)
            .orElseThrow(() -> new IllegalArgumentException(
                "Evidence not found: " + evidenceId));
    }
}
