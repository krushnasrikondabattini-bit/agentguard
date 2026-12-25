package com.agentguard.dto.replay;

import com.agentguard.enums.ExecutionEventType;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public record ReplayTimelineEvent(
        UUID eventId,
        ExecutionEventType eventType,
        String eventName,
        String eventDetails,
        LocalDateTime occurredAt,
        List<ReplayEvidence> evidence
) {}
