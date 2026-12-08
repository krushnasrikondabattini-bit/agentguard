
package com.agentguard.dto.investigation;

import com.agentguard.enums.ExecutionStatus;

import java.time.LocalDateTime;
import java.util.UUID;

public record InvestigationExecutionResponse(

    UUID executionId,
    ExecutionStatus status,
    String inputData,
    String outputData,
    String errorMessage,
    LocalDateTime startedAt,
    LocalDateTime completedAt,
    Long durationMs

) {}
