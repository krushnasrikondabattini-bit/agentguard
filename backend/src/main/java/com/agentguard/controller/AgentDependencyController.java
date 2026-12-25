
package com.agentguard.controller;

import com.agentguard.dto.dependency.AgentDependencyRequest;
import com.agentguard.dto.dependency.AgentDependencyResponse;
import com.agentguard.service.AgentDependencyService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class AgentDependencyController {

    private final AgentDependencyService dependencyService;

    public AgentDependencyController(
            AgentDependencyService dependencyService) {

        this.dependencyService = dependencyService;
    }

    @PostMapping("/dependencies")
    public ResponseEntity<AgentDependencyResponse> createDependency(
            @Valid @RequestBody AgentDependencyRequest request) {

        AgentDependencyResponse response =
                dependencyService.createDependency(request);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(response);
    }

    @GetMapping("/dependencies")
    public ResponseEntity<List<AgentDependencyResponse>>
            getAllDependencies() {

        return ResponseEntity.ok(
                dependencyService.getAllDependencies()
        );
    }

    @GetMapping("/agents/{agentId}/downstream")
    public ResponseEntity<List<AgentDependencyResponse>>
            getDownstream(@PathVariable UUID agentId) {

        return ResponseEntity.ok(
                dependencyService.getDownstream(agentId)
        );
    }

    @GetMapping("/agents/{agentId}/upstream")
    public ResponseEntity<List<AgentDependencyResponse>>
            getUpstream(@PathVariable UUID agentId) {

        return ResponseEntity.ok(
                dependencyService.getUpstream(agentId)
        );
    }
}
