
package com.agentguard.service;

import com.agentguard.dto.dependency.FailurePropagationResponse;
import com.agentguard.model.AgentDependency;
import com.agentguard.model.AgentExecution;
import com.agentguard.repository.AgentDependencyRepository;
import com.agentguard.repository.AgentExecutionRepository;
import com.agentguard.repository.AgentRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Service
public class FailurePropagationService {

    private final AgentDependencyRepository dependencyRepository;
    private final AgentExecutionRepository executionRepository;
    private final AgentRepository agentRepository;

    public FailurePropagationService(
            AgentDependencyRepository dependencyRepository,
            AgentExecutionRepository executionRepository,
            AgentRepository agentRepository) {

        this.dependencyRepository = dependencyRepository;
        this.executionRepository = executionRepository;
        this.agentRepository = agentRepository;
    }

    @Transactional(readOnly = true)
    public FailurePropagationResponse analyzeFailure(
            UUID agentId,
            UUID executionId) {

        AgentExecution execution = executionRepository
                .findById(executionId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Execution not found."
                ));

        if (!execution.getAgent().getAgentId().equals(agentId)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Execution does not belong to the supplied agent."
            );
        }

        if (execution.getStatus() == null
                || !"FAILED".equals(execution.getStatus().name())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Failure propagation requires a FAILED execution."
            );
        }

        var failedAgent = agentRepository.findById(agentId)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Failed agent not found."
                ));

        List<FailurePropagationResponse.AffectedAgent> affected =
                new ArrayList<>();

        Set<UUID> visited = new HashSet<>();

        ArrayDeque<TraversalNode> queue = new ArrayDeque<>();

        visited.add(agentId);
        queue.add(new TraversalNode(agentId, 0));

        while (!queue.isEmpty()) {

            TraversalNode current = queue.remove();

            List<AgentDependency> dependencies =
                    dependencyRepository
                            .findBySourceAgent_AgentId(
                                    current.agentId()
                            );

            for (AgentDependency dependency : dependencies) {

                var target = dependency.getTargetAgent();

                UUID targetId = target.getAgentId();

                if (!visited.add(targetId)) {
                    continue;
                }

                int distance = current.distance() + 1;

                String impactLevel =
                        distance == 1 ? "DIRECT" : "INDIRECT";

                affected.add(
                        new FailurePropagationResponse.AffectedAgent(
                                targetId,
                                target.getName(),
                                impactLevel,
                                distance,
                                dependency.getDependencyType(),
                                "POTENTIALLY_AFFECTED"
                        )
                );

                queue.add(new TraversalNode(targetId, distance));
            }
        }

        return new FailurePropagationResponse(
                failedAgent.getAgentId(),
                failedAgent.getName(),
                execution.getExecutionId(),
                "CONFIRMED",
                affected,
                true
        );
    }

    private record TraversalNode(
            UUID agentId,
            int distance
    ) {}
}
