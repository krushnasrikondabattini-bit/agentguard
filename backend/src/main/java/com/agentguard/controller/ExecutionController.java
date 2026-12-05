
package com.agentguard.controller;

import com.agentguard.dto.execution.ExecutionStartRequest;
import com.agentguard.dto.execution.ExecutionCompleteRequest;
import com.agentguard.dto.execution.ExecutionFailRequest;
import com.agentguard.dto.execution.ExecutionResponse;
import com.agentguard.model.AgentExecution;
import com.agentguard.service.ExecutionTrackingService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1")
public class ExecutionController {

    private final ExecutionTrackingService executionTrackingService;

    public ExecutionController(
            ExecutionTrackingService executionTrackingService) {
        this.executionTrackingService = executionTrackingService;
    }

    @PostMapping("/agents/{agentId}/executions")
    public ExecutionResponse startExecution(
            @PathVariable UUID agentId,
            @Valid @RequestBody ExecutionStartRequest request) {

        AgentExecution execution =
                executionTrackingService.startExecution(
                        agentId, request.inputData()
                );

        return convertToResponse(execution);
    }

    @PutMapping("/executions/{executionId}/complete")
    public ExecutionResponse completeExecution(
            @PathVariable UUID executionId,
            @Valid @RequestBody ExecutionCompleteRequest request) {

        AgentExecution execution =
                executionTrackingService.completeExecution(
                        executionId, request.outputData()
                );

        return convertToResponse(execution);
    }

    @PutMapping("/executions/{executionId}/fail")
    public ExecutionResponse failExecution(
            @PathVariable UUID executionId,
            @Valid @RequestBody ExecutionFailRequest request) {

        AgentExecution execution =
                executionTrackingService.failExecution(
                        executionId, request.errorMessage()
                );

        return convertToResponse(execution);
    }

    @GetMapping("/executions/{executionId}")
    public ExecutionResponse getExecution(
            @PathVariable UUID executionId) {

        return convertToResponse(
                executionTrackingService.getExecutionById(executionId)
        );
    }

    @GetMapping("/agents/{agentId}/executions")
    public List<ExecutionResponse> getAgentExecutions(
            @PathVariable UUID agentId) {

        return executionTrackingService.getAgentExecutions(agentId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private ExecutionResponse convertToResponse(
            AgentExecution execution) {

        return new ExecutionResponse(
                execution.getExecutionId(),
                execution.getAgent().getAgentId(),
                execution.getStatus(),
                execution.getInputData(),
                execution.getOutputData(),
                execution.getErrorMessage(),
                execution.getStartedAt(),
                execution.getCompletedAt(),
                execution.getDurationMs()
        );
    }
}
