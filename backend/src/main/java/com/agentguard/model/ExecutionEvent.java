
package com.agentguard.model;

import com.agentguard.enums.ExecutionEventType;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "execution_events")
public class ExecutionEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID eventId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "execution_id", nullable = false)
    private AgentExecution execution;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ExecutionEventType eventType;

    @Column(nullable = false, length = 200)
    private String eventName;

    @Column(columnDefinition = "TEXT")
    private String eventDetails;

    @Column(nullable = false, updatable = false)
    private LocalDateTime occurredAt;

    public ExecutionEvent() {
    }

    @PrePersist
    protected void onCreate() {
        occurredAt = LocalDateTime.now();
    }

    public UUID getEventId() {
        return eventId;
    }

    public AgentExecution getExecution() {
        return execution;
    }

    public void setExecution(AgentExecution execution) {
        this.execution = execution;
    }

    public ExecutionEventType getEventType() {
        return eventType;
    }

    public void setEventType(ExecutionEventType eventType) {
        this.eventType = eventType;
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getEventDetails() {
        return eventDetails;
    }

    public void setEventDetails(String eventDetails) {
        this.eventDetails = eventDetails;
    }

    public LocalDateTime getOccurredAt() {
        return occurredAt;
    }
}
