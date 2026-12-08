
package com.agentguard.controller;

import com.agentguard.dto.evidence.IncidentEvidenceRequest;
import com.agentguard.dto.evidence.IncidentEvidenceResponse;
import com.agentguard.model.IncidentEvidence;
import com.agentguard.service.IncidentEvidenceService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/evidence")
public class IncidentEvidenceController {

    private final IncidentEvidenceService evidenceService;

    public IncidentEvidenceController(
            IncidentEvidenceService evidenceService) {
        this.evidenceService = evidenceService;
    }

    @PostMapping
    public IncidentEvidenceResponse addEvidence(
            @Valid @RequestBody IncidentEvidenceRequest request) {

        return convertToResponse(
            evidenceService.addEvidence(request));
    }

    @GetMapping("/incidents/{incidentId}")
    public List<IncidentEvidenceResponse> getIncidentEvidence(
            @PathVariable UUID incidentId) {

        return evidenceService.getIncidentEvidence(incidentId)
            .stream()
            .map(this::convertToResponse)
            .toList();
    }

    @GetMapping("/{evidenceId}")
    public IncidentEvidenceResponse getEvidenceById(
            @PathVariable UUID evidenceId) {

        return convertToResponse(
            evidenceService.getEvidenceById(evidenceId));
    }

    private IncidentEvidenceResponse convertToResponse(
            IncidentEvidence evidence) {

        return new IncidentEvidenceResponse(
            evidence.getEvidenceId(),
            evidence.getIncident().getIncidentId(),
            evidence.getEvent() != null
                ? evidence.getEvent().getEventId()
                : null,
            evidence.getEvidenceType(),
            evidence.getTitle(),
            evidence.getDetails(),
            evidence.getCreatedAt()
        );
    }
}
