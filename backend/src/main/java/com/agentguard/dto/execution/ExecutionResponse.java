
package com.agentguard.dto.execution;

import com.agentguard.enums.ExecutionStatus;
import java.time.LocalDateTime;
import java.util.UUID;

public record ExecutionResponse(
        UUID executionId,
        UUID agentId,
        ExecutionStatus status,
        String inputData,
        String outputData,
        String errorMessage,
        LocalDateTime startedAt,
        LocalDateTime completedAt,
        Long durationMs
) {}
