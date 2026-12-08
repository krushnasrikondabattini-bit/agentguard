package com.agentguard.repository;

import com.agentguard.model.ExecutionEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ExecutionEventRepository
        extends JpaRepository<ExecutionEvent, UUID> {

    // Existing method: retrieves all events for an execution
    List<ExecutionEvent> findByExecution_ExecutionId(UUID executionId);

    // Day 9 method: retrieves events in chronological order
    List<ExecutionEvent> findByExecution_ExecutionIdOrderByOccurredAtAsc(
            UUID executionId);
}