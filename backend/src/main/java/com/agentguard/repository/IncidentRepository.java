
package com.agentguard.repository;

import com.agentguard.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface IncidentRepository
        extends JpaRepository<Incident, UUID> {

    List<Incident> findByAgent_AgentId(UUID agentId);

    Optional<Incident> findByExecution_ExecutionId(UUID executionId);

    boolean existsByExecution_ExecutionId(UUID executionId);
}
