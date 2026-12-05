
package com.agentguard.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.UUID;
import com.agentguard.enums.ExecutionStatus;

@Entity
@Table(name = "agent_executions")
public class AgentExecution {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID executionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "agent_id", nullable = false)
    private Agent agent;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExecutionStatus status;

    @Column(columnDefinition = "TEXT")
    private String inputData;

    @Column(columnDefinition = "TEXT")
    private String outputData;

    @Column(columnDefinition = "TEXT")
    private String errorMessage;

    @Column(nullable = false, updatable = false)
    private LocalDateTime startedAt;

    private LocalDateTime completedAt;

    private Long durationMs;

    public AgentExecution() {
    }

    public AgentExecution(Agent agent, String inputData) {
        this.agent = agent;
        this.inputData = inputData;
        this.status = ExecutionStatus.RUNNING;
    }

    @PrePersist
    protected void onCreate() {
        if (startedAt == null) {
            startedAt = LocalDateTime.now();
        }
        if (status == null) {
            status = ExecutionStatus.RUNNING;
        }
    }

    public UUID getExecutionId() {
        return executionId;
    }

    public Agent getAgent() {
        return agent;
    }

    public ExecutionStatus getStatus() {
        return status;
    }

    public String getInputData() {
        return inputData;
    }

    public String getOutputData() {
        return outputData;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public LocalDateTime getStartedAt() {
        return startedAt;
    }

    public LocalDateTime getCompletedAt() {
        return completedAt;
    }

    public Long getDurationMs() {
        return durationMs;
    }

    public void complete(String outputData) {
        this.outputData = outputData;
        this.status = ExecutionStatus.SUCCESS;
        this.completedAt = LocalDateTime.now();
        this.durationMs = java.time.Duration.between(
                startedAt, completedAt
        ).toMillis();
    }

    public void fail(String errorMessage) {
        this.errorMessage = errorMessage;
        this.status = ExecutionStatus.FAILED;
        this.completedAt = LocalDateTime.now();
        this.durationMs = java.time.Duration.between(
                startedAt, completedAt
        ).toMillis();
    }
}
