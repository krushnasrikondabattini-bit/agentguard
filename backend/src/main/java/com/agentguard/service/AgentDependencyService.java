
package com.agentguard.service;

import com.agentguard.dto.dependency.AgentDependencyRequest;
import com.agentguard.dto.dependency.AgentDependencyResponse;
import com.agentguard.model.Agent;
import com.agentguard.model.AgentDependency;
import com.agentguard.repository.AgentDependencyRepository;
import com.agentguard.repository.AgentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class AgentDependencyService {

    private final AgentDependencyRepository dependencyRepository;
    private final AgentRepository agentRepository;

    public AgentDependencyService(
            AgentDependencyRepository dependencyRepository,
            AgentRepository agentRepository) {

        this.dependencyRepository = dependencyRepository;
        this.agentRepository = agentRepository;
    }

    @Transactional
    public AgentDependencyResponse createDependency(
            AgentDependencyRequest request) {

        UUID sourceId = request.sourceAgentId();
        UUID targetId = request.targetAgentId();

        if (sourceId.equals(targetId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "An agent cannot depend on itself."
            );
        }

        Agent source = agentRepository.findById(sourceId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Source agent not found."
                ));

        Agent target = agentRepository.findById(targetId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Target agent not found."
                ));

        if (dependencyRepository
                .existsBySourceAgent_AgentIdAndTargetAgent_AgentId(
                        sourceId, targetId)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "This dependency already exists."
            );
        }

        String dependencyType =
                request.dependencyType().trim().toUpperCase();

        if (!dependencyType.equals("REQUIRED")
                && !dependencyType.equals("OPTIONAL")) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Dependency type must be REQUIRED or OPTIONAL."
            );
        }

        if (pathExists(targetId, sourceId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Circular dependency detected."
            );
        }

        AgentDependency dependency = new AgentDependency(
                source,
                target,
                dependencyType
        );

        return toResponse(dependencyRepository.save(dependency));
    }

    @Transactional(readOnly = true)
    public List<AgentDependencyResponse> getDownstream(UUID agentId) {

        requireAgent(agentId);

        return dependencyRepository
                .findBySourceAgent_AgentId(agentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AgentDependencyResponse> getUpstream(UUID agentId) {

        requireAgent(agentId);

        return dependencyRepository
                .findByTargetAgent_AgentId(agentId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<AgentDependencyResponse> getAllDependencies() {

        return dependencyRepository.findAll()
                .stream()
                .map(this::toResponse)
                .toList();
    }

    private Agent requireAgent(UUID agentId) {

        return agentRepository.findById(agentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Agent not found: " + agentId
                ));
    }

    private boolean pathExists(UUID startId, UUID destinationId) {

        Set<UUID> visited = new HashSet<>();
        ArrayDeque<UUID> queue = new ArrayDeque<>();

        queue.add(startId);
        visited.add(startId);

        while (!queue.isEmpty()) {

            UUID current = queue.remove();

            if (current.equals(destinationId)) {
                return true;
            }

            for (AgentDependency dependency :
                    dependencyRepository
                            .findBySourceAgent_AgentId(current)) {

                UUID nextId =
                        dependency.getTargetAgent().getAgentId();

                if (visited.add(nextId)) {
                    queue.add(nextId);
                }
            }
        }

        return false;
    }

    private AgentDependencyResponse toResponse(
            AgentDependency dependency) {

        return new AgentDependencyResponse(
                dependency.getDependencyId(),

                dependency.getSourceAgent().getAgentId(),
                dependency.getSourceAgent().getName(),

                dependency.getTargetAgent().getAgentId(),
                dependency.getTargetAgent().getName(),

                dependency.getDependencyType(),
                dependency.getCreatedAt()
        );
    }
}
