
package com.agentguard.repository;

import com.agentguard.model.AgentDependency;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface AgentDependencyRepository
        extends JpaRepository<AgentDependency, UUID> {

    // Find dependencies originating from an agent
    List<AgentDependency> findBySourceAgent_AgentId(UUID sourceAgentId);

    // Find dependencies pointing to an agent
    List<AgentDependency> findByTargetAgent_AgentId(UUID targetAgentId);

    // Check whether a dependency already exists
    boolean existsBySourceAgent_AgentIdAndTargetAgent_AgentId(
            UUID sourceAgentId,
            UUID targetAgentId
    );
}
