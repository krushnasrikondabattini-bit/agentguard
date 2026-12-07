
package com.agentguard.service;

import com.agentguard.dto.incident.IncidentCreateRequest;
import com.agentguard.enums.ExecutionStatus;
import com.agentguard.enums.IncidentStatus;
import com.agentguard.exception.AgentNotFoundException;
import com.agentguard.model.AgentExecution;
import com.agentguard.model.Incident;
import com.agentguard.repository.AgentExecutionRepository;
import com.agentguard.repository.IncidentRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final AgentExecutionRepository executionRepository;

    public IncidentService(
            IncidentRepository incidentRepository,
            AgentExecutionRepository executionRepository) {
        this.incidentRepository = incidentRepository;
        this.executionRepository = executionRepository;
    }

    @Transactional
    public Incident createIncident(IncidentCreateRequest request) {

        AgentExecution execution = executionRepository
                .findById(request.executionId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Execution not found: " + request.executionId()));

        if (execution.getStatus() != ExecutionStatus.FAILED) {
            throw new IllegalStateException(
                    "Incidents can only be created for failed executions");
        }

        if (incidentRepository.existsByExecution_ExecutionId(
                request.executionId())) {
            throw new IllegalStateException(
                    "An incident already exists for this execution");
        }

        Incident incident = new Incident();

        incident.setExecution(execution);
        incident.setAgent(execution.getAgent());
        incident.setTitle(request.title());
        incident.setDescription(request.description());
        incident.setSeverity(request.severity());
        incident.setStatus(IncidentStatus.OPEN);

        return incidentRepository.save(incident);
    }

    @Transactional(readOnly = true)
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Incident getIncidentById(UUID incidentId) {
        return incidentRepository.findById(incidentId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Incident not found: " + incidentId));
    }

    @Transactional(readOnly = true)
    public List<Incident> getAgentIncidents(UUID agentId) {
        return incidentRepository.findByAgent_AgentId(agentId);
    }

    @Transactional
    public Incident updateIncidentStatus(
            UUID incidentId, IncidentStatus status) {

        Incident incident = getIncidentById(incidentId);

        if (incident.getStatus() == IncidentStatus.RESOLVED) {
            throw new IllegalStateException(
                    "Resolved incidents cannot be modified");
        }

        if (status == IncidentStatus.RESOLVED) {
            throw new IllegalArgumentException(
                    "Use the resolve endpoint to resolve an incident");
        }

        incident.setStatus(status);

        return incidentRepository.save(incident);
    }

    @Transactional
    public Incident resolveIncident(UUID incidentId, String resolution) {

        Incident incident = getIncidentById(incidentId);

        if (incident.getStatus() == IncidentStatus.RESOLVED) {
            throw new IllegalStateException(
                    "Incident is already resolved");
        }

        incident.setResolution(resolution);
        incident.setStatus(IncidentStatus.RESOLVED);
        incident.setResolvedAt(LocalDateTime.now());

        return incidentRepository.save(incident);
    }
}
