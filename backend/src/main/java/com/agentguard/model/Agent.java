
package com.agentguard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "agents")
public class Agent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID agentId;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String framework;

    @Column(length = 1000)
    private String description;

    @Column(nullable = false)
    private String status;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public Agent() {
    }

    public Agent(String name, String framework, String description) {
        this.name = name;
        this.framework = framework;
        this.description = description;
        this.status = "REGISTERED";
    }

    @PrePersist
    protected void onCreate() {
        if (createdAt == null) {
            createdAt = LocalDateTime.now();
        }
        if (status == null) {
            status = "REGISTERED";
        }
    }

    public UUID getAgentId() {
        return agentId;
    }

    public String getName() {
        return name;
    }

    public String getFramework() {
        return framework;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
    
    public void updateDetails(String name, String framework, String description) {
        this.name = name;
        this.framework = framework;
        this.description = description;
    }

}
