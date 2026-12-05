
package com.agentguard.repository;

import com.agentguard.model.AgentExecution;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AgentExecutionRepository
        extends JpaRepository<AgentExecution, UUID> {

    List<AgentExecution> findByAgent_AgentId(UUID agentId);
}
