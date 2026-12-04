
package com.agentguard.service;

import com.agentguard.model.Agent;
import com.agentguard.repository.AgentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class AgentRegistryService {

    private final AgentRepository agentRepository;

    public AgentRegistryService(AgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    public Agent registerAgent(Agent agent) {
        return agentRepository.save(agent);
    }

    public List<Agent> getAllAgents() {
        return agentRepository.findAll();
    }

    public Agent getAgentById(UUID agentId) {
        return agentRepository.findById(agentId)
                .orElseThrow(() ->
                        new RuntimeException("Agent not found: " + agentId));
    }
}
