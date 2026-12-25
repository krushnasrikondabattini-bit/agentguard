## Multi-Agent Failure Propagation Engine

AgentGuard maintains a dependency graph between registered AI agents.

### Dependency Management
- Stores upstream and downstream relationships.
- Supports REQUIRED and OPTIONAL dependencies.
- Rejects duplicate and self-dependencies.
- Prevents circular dependency relationships.

### Failure Propagation
- Uses Breadth-First Search (BFS).
- Identifies direct and indirect downstream agents.
- Avoids duplicate traversal using a visited set.
- Distinguishes confirmed execution failures from potential downstream impacts.

### Impact Classification
- DIRECT: One dependency edge away.
- INDIRECT: Two or more dependency edges away.
- POTENTIALLY_AFFECTED: Impact is inferred from dependency relationships, not confirmed execution failure.

### Validation and Safety
- Rejects executions belonging to a different agent.
- Rejects executions that are not in FAILED status.
- Requires human review for recovery decisions.
- Does not automatically execute recovery operations.

### Verification
- Five agents registered successfully.
- Four dependency relationships created.
- Duplicate dependency rejection verified (HTTP 409).
- Circular dependency rejection verified (HTTP 400).
- Direct and indirect failure propagation verified.
- Human-review requirement verified.
- Invalid execution ownership and status checks verified (HTTP 400).
## Execution Replay Engine

AgentGuard provides a read-only execution replay capability that reconstructs an agent execution from its recorded execution data, timeline events, and incident evidence.

### Replay Capabilities
- Retrieves execution details, including agent information, input, output, status, error, and timestamps.
- Retrieves execution events in chronological order.
- Reconstructs a unified timeline containing recorded events.
- Identifies the first TOOL_FAILED or EXECUTION_FAILED event as the failure point.
- Reports the total number of timeline events.
- Marks RUNNING executions as PARTIAL and completed executions as COMPLETE.

### Evidence Association
- Retrieves evidence associated with the execution's incident.
- Links evidence to its corresponding timeline event when the event belongs to the replayed execution.
- Identifies evidence that is not linked to a timeline event.
- Identifies evidence linked to events outside the current replay.
- Exposes evidence association status in the replay response.

### API
- GET /api/v1/executions/{executionId}/replay

### Safety and Reliability
- Replay is read-only and does not re-execute agents.
- Does not retry external service operations or transactions.
- Failed executions require human review.
- Uncertain payment outcomes must be verified before further transaction actions.

### Verification
- Failed Payment Agent execution replay verified.
- Running execution replay verified as PARTIAL.
- Four chronological execution events reconstructed successfully.
- TOOL_FAILED correctly identified as the failure point.
- Incident created and linked to the correct failed execution.
- TOOL_FAILURE evidence linked to the payment timeout event.
- Evidence association verified as LINKED_TO_REPLAY_EVENT.
- Invalid UUID rejected with HTTP 400.
- Unknown execution UUID returned HTTP 404.
- Maven tests passed.

### Known Demo Limitation
The four timeline events used in the replay demonstration were inserted after the original execution completed. Their ordering is correct, but their timestamps do not represent the original execution's actual event times. Future improvements should record events during execution.

- Replay responses expose evidence association status, including LINKED_TO_REPLAY_EVENT.
