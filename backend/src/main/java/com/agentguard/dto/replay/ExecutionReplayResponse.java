package com.agentguard.dto.replay;

import com.agentguard.enums.ExecutionStatus;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ExecutionReplayResponse(
        UUID executionId,
        UUID agentId,
        String agentName,
        ExecutionStatus executionStatus,
        String inputData,
        String outputData,
        String errorMessage,
        LocalDateTime startedAt,
        LocalDateTime completedAt,
        Long durationMs,
        List<ReplayTimelineEvent> timeline,
        List<ReplayEvidence> unlinkedEvidence,
        ReplayTimelineEvent failurePoint,
        int totalEvents,
        String replayStatus,
        boolean requiresHumanReview
) {}
