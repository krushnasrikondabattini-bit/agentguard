
package com.agentguard.service;

import com.agentguard.enums.ExecutionStatus;
import com.agentguard.exception.AgentNotFoundException;
import com.agentguard.model.Agent;
import com.agentguard.model.AgentExecution;
import com.agentguard.repository.AgentExecutionRepository;
import com.agentguard.repository.AgentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ExecutionTrackingService {

    private final AgentExecutionRepository executionRepository;
    private final AgentRepository agentRepository;

    public ExecutionTrackingService(
            AgentExecutionRepository executionRepository,
            AgentRepository agentRepository) {
        this.executionRepository = executionRepository;
        this.agentRepository = agentRepository;
    }

    @Transactional
    public AgentExecution startExecution(UUID agentId, String inputData) {

        Agent agent = agentRepository.findById(agentId)
                .orElseThrow(() ->
                        new AgentNotFoundException(
                                "Agent not found: " + agentId
                        ));

        AgentExecution execution =
                new AgentExecution(agent, inputData);

        return executionRepository.save(execution);
    }

    @Transactional
    public AgentExecution completeExecution(
            UUID executionId, String outputData) {

        AgentExecution execution = getExecutionById(executionId);

        validateRunning(execution);

        execution.complete(outputData);

        return executionRepository.save(execution);
    }

    @Transactional
    public AgentExecution failExecution(
            UUID executionId, String errorMessage) {

        AgentExecution execution = getExecutionById(executionId);

        validateRunning(execution);

        execution.fail(errorMessage);

        return executionRepository.save(execution);
    }

    @Transactional(readOnly = true)
    public AgentExecution getExecutionById(UUID executionId) {

        return executionRepository.findById(executionId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Execution not found: " + executionId
                        ));
    }

    @Transactional(readOnly = true)
    public List<AgentExecution> getAgentExecutions(UUID agentId) {

        if (!agentRepository.existsById(agentId)) {
            throw new AgentNotFoundException(
                    "Agent not found: " + agentId
            );
        }

        return executionRepository.findByAgent_AgentId(agentId);
    }

    private void validateRunning(AgentExecution execution) {

        if (execution.getStatus() != ExecutionStatus.RUNNING) {
            throw new IllegalStateException(
                    "Execution is already completed and cannot be modified"
            );
        }
    }
}
