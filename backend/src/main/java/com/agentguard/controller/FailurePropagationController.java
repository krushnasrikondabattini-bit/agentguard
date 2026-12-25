
package com.agentguard.controller;

import com.agentguard.dto.dependency.FailureImpactRequest;
import com.agentguard.dto.dependency.FailurePropagationResponse;
import com.agentguard.service.FailurePropagationService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/agents")
public class FailurePropagationController {

    private final FailurePropagationService propagationService;

    public FailurePropagationController(
            FailurePropagationService propagationService) {

        this.propagationService = propagationService;
    }

    @PostMapping("/{agentId}/failure-impact")
    public ResponseEntity<FailurePropagationResponse> analyzeFailure(
            @PathVariable UUID agentId,
            @Valid @RequestBody FailureImpactRequest request) {

        FailurePropagationResponse response =
                propagationService.analyzeFailure(
                        agentId,
                        request.executionId()
                );

        return ResponseEntity.ok(response);
    }
}
