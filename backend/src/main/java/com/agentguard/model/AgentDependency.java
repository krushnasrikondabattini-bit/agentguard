
package com.agentguard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(
    name = "agent_dependencies",
    uniqueConstraints = {
        @UniqueConstraint(
            name = "uk_agent_dependency_pair",
            columnNames = {"source_agent_id", "target_agent_id"}
        )
    }
)
public class AgentDependency {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID dependencyId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "source_agent_id", nullable = false)
    private Agent sourceAgent;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "target_agent_id", nullable = false)
    private Agent targetAgent;

    @Column(nullable = false, length = 30)
    private String dependencyType;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public AgentDependency() {
    }

    public AgentDependency(
            Agent sourceAgent,
            Agent targetAgent,
            String dependencyType
    ) {
        this.sourceAgent = sourceAgent;
        this.targetAgent = targetAgent;
        this.dependencyType = dependencyType;
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
    }

    public UUID getDependencyId() {
        return dependencyId;
    }

    public Agent getSourceAgent() {
        return sourceAgent;
    }

    public Agent getTargetAgent() {
        return targetAgent;
    }

    public String getDependencyType() {
        return dependencyType;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}
