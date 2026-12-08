
package com.agentguard.repository;

import com.agentguard.model.ExecutionEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ExecutionEventRepository
        extends JpaRepository<ExecutionEvent, UUID> {

    List<ExecutionEvent> findByExecution_ExecutionId(UUID executionId);
}
