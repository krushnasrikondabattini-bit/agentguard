
package com.agentguard.controller;

import com.agentguard.dto.incident.IncidentCreateRequest;
import com.agentguard.dto.incident.IncidentStatusRequest;
import com.agentguard.dto.incident.IncidentResolveRequest;
import com.agentguard.dto.incident.IncidentResponse;
import com.agentguard.model.Incident;
import com.agentguard.service.IncidentService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/incidents")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @PostMapping
    public IncidentResponse createIncident(
            @Valid @RequestBody IncidentCreateRequest request) {

        return convertToResponse(
                incidentService.createIncident(request));
    }

    @GetMapping
    public List<IncidentResponse> getAllIncidents() {

        return incidentService.getAllIncidents()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{incidentId}")
    public IncidentResponse getIncidentById(
            @PathVariable UUID incidentId) {

        return convertToResponse(
                incidentService.getIncidentById(incidentId));
    }

    @GetMapping("/agents/{agentId}")
    public List<IncidentResponse> getAgentIncidents(
            @PathVariable UUID agentId) {

        return incidentService.getAgentIncidents(agentId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @PutMapping("/{incidentId}/status")
    public IncidentResponse updateIncidentStatus(
            @PathVariable UUID incidentId,
            @Valid @RequestBody IncidentStatusRequest request) {

        return convertToResponse(
                incidentService.updateIncidentStatus(
                        incidentId, request.status()));
    }

    @PutMapping("/{incidentId}/resolve")
    public IncidentResponse resolveIncident(
            @PathVariable UUID incidentId,
            @Valid @RequestBody IncidentResolveRequest request) {

        return convertToResponse(
                incidentService.resolveIncident(
                        incidentId, request.resolution()));
    }

    private IncidentResponse convertToResponse(Incident incident) {

        return new IncidentResponse(
                incident.getIncidentId(),
                incident.getExecution().getExecutionId(),
                incident.getAgent().getAgentId(),
                incident.getTitle(),
                incident.getDescription(),
                incident.getSeverity(),
                incident.getStatus(),
                incident.getResolution(),
                incident.getCreatedAt(),
                incident.getUpdatedAt(),
                incident.getResolvedAt()
        );
    }
}
