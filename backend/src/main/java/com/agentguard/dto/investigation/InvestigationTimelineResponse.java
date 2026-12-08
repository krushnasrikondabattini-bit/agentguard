
package com.agentguard.dto.investigation;

import com.agentguard.enums.ExecutionEventType;

import java.time.LocalDateTime;
import java.util.UUID;

public record InvestigationTimelineResponse(

    UUID eventId,
    ExecutionEventType eventType,
    String eventName,
    String eventDetails,
    LocalDateTime occurredAt

) {}
