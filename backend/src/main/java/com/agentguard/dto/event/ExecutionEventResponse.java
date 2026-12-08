
package com.agentguard.dto.event;

import com.agentguard.enums.ExecutionEventType;

import java.time.LocalDateTime;
import java.util.UUID;

public record ExecutionEventResponse(

    UUID eventId,
    UUID executionId,
    ExecutionEventType eventType,
    String eventName,
    String eventDetails,
    LocalDateTime occurredAt

) {}
