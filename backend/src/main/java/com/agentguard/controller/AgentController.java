
package com.agentguard.controller;

import com.agentguard.dto.AgentRegistrationRequest;
import com.agentguard.dto.AgentRegistrationResponse;
import com.agentguard.model.Agent;
import com.agentguard.service.AgentRegistryService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/agents")
public class AgentController {

    private final AgentRegistryService agentRegistryService;

    public AgentController(AgentRegistryService agentRegistryService) {
        this.agentRegistryService = agentRegistryService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgentRegistrationResponse registerAgent(
            @Valid @RequestBody AgentRegistrationRequest request) {

        Agent agent = new Agent(
                request.name(),
                request.framework(),
                request.description()
        );

        return convertToResponse(
                agentRegistryService.registerAgent(agent)
        );
    }

    @GetMapping
    public List<AgentRegistrationResponse> getAllAgents() {
        return agentRegistryService.getAllAgents()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{agentId}")
    public AgentRegistrationResponse getAgentById(
            @PathVariable UUID agentId) {

        return convertToResponse(
                agentRegistryService.getAgentById(agentId)
        );
    }

    @PutMapping("/{agentId}")
    public AgentRegistrationResponse updateAgent(
            @PathVariable UUID agentId,
            @Valid @RequestBody AgentRegistrationRequest request) {

        Agent updatedAgent = agentRegistryService.updateAgent(
                agentId,
                request.name(),
                request.framework(),
                request.description()
        );

        return convertToResponse(updatedAgent);
    }

    @DeleteMapping("/{agentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteAgent(@PathVariable UUID agentId) {
        agentRegistryService.deleteAgent(agentId);
    }

    private AgentRegistrationResponse convertToResponse(Agent agent) {
        return new AgentRegistrationResponse(
                agent.getAgentId(),
                agent.getName(),
                agent.getFramework(),
                agent.getDescription(),
                agent.getStatus(),
                agent.getCreatedAt()
        );
    }
}
