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