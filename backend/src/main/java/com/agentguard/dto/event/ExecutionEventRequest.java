
package com.agentguard.dto.event;

import com.agentguard.enums.ExecutionEventType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record ExecutionEventRequest(

    @NotNull(message = "Execution ID is required")
    UUID executionId,

    @NotNull(message = "Event type is required")
    ExecutionEventType eventType,

    @NotBlank(message = "Event name is required")
    @Size(max = 200, message = "Event name must not exceed 200 characters")
    String eventName,

    @Size(max = 10000, message = "Event details must not exceed 10000 characters")
    String eventDetails

) {}
