
package com.agentguard.service;

import com.agentguard.dto.event.ExecutionEventRequest;
import com.agentguard.model.AgentExecution;
import com.agentguard.model.ExecutionEvent;
import com.agentguard.repository.AgentExecutionRepository;
import com.agentguard.repository.ExecutionEventRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class ExecutionEventService {

    private final ExecutionEventRepository eventRepository;
    private final AgentExecutionRepository executionRepository;

    public ExecutionEventService(
            ExecutionEventRepository eventRepository,
            AgentExecutionRepository executionRepository) {

        this.eventRepository = eventRepository;
        this.executionRepository = executionRepository;
    }

    @Transactional
    public ExecutionEvent recordEvent(ExecutionEventRequest request) {

        AgentExecution execution = executionRepository
                .findById(request.executionId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Execution not found: " + request.executionId()));

        ExecutionEvent event = new ExecutionEvent();

        event.setExecution(execution);
        event.setEventType(request.eventType());
        event.setEventName(request.eventName());
        event.setEventDetails(request.eventDetails());

        return eventRepository.save(event);
    }

    @Transactional(readOnly = true)
    public List<ExecutionEvent> getExecutionEvents(UUID executionId) {

        if (!executionRepository.existsById(executionId)) {
            throw new IllegalArgumentException(
                    "Execution not found: " + executionId);
        }

        return eventRepository.findByExecution_ExecutionId(executionId);
    }

    @Transactional(readOnly = true)
    public ExecutionEvent getEventById(UUID eventId) {

        return eventRepository.findById(eventId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Event not found: " + eventId));
    }
}
