
package com.agentguard.controller;

import com.agentguard.dto.event.ExecutionEventRequest;
import com.agentguard.dto.event.ExecutionEventResponse;
import com.agentguard.model.ExecutionEvent;
import com.agentguard.service.ExecutionEventService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
public class ExecutionEventController {

    private final ExecutionEventService eventService;

    public ExecutionEventController(ExecutionEventService eventService) {
        this.eventService = eventService;
    }

    @PostMapping
    public ExecutionEventResponse recordEvent(
            @Valid @RequestBody ExecutionEventRequest request) {

        return convertToResponse(eventService.recordEvent(request));
    }

    @GetMapping("/executions/{executionId}")
    public List<ExecutionEventResponse> getExecutionEvents(
            @PathVariable UUID executionId) {

        return eventService.getExecutionEvents(executionId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    @GetMapping("/{eventId}")
    public ExecutionEventResponse getEventById(
            @PathVariable UUID eventId) {

        return convertToResponse(eventService.getEventById(eventId));
    }

    private ExecutionEventResponse convertToResponse(ExecutionEvent event) {

        return new ExecutionEventResponse(
                event.getEventId(),
                event.getExecution().getExecutionId(),
                event.getEventType(),
                event.getEventName(),
                event.getEventDetails(),
                event.getOccurredAt()
        );
    }
}
