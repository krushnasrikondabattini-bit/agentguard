## Advanced Investigation – Day 12

### Evidence Quality Analysis

The investigation service evaluates the availability of:

- Incident descriptions
- Error messages
- Execution events
- Incident evidence

Evidence quality is classified as GOOD, PARTIAL or LIMITED.

### Weighted Failure Classification

The classifier evaluates evidence from different sources using deterministic weights.

| Evidence Source | Weight |
|---|---:|
| Incident title | 2 |
| Incident description | 1 |
| Error message | 4 |
| Incident evidence | 2 |
| Execution events | 1 |

### Failure Categories

- PAYMENT_FAILURE
- SERVICE_TIMEOUT
- DATABASE_FAILURE
- TOOL_OR_API_FAILURE
- UNKNOWN

### Classification Metadata

The workflow internally tracks:

- Classification score
- Classification strength
- Matched signals
- Conflicting signals
- Missing evidence

These heuristic indicators are not calibrated probabilities.

### Investigation Improvements

- Evidence availability assessment
- Weighted failure classification
- Conflicting signal detection
- Preliminary diagnostic findings
- Evidence-dependent recommendations
- Human review requirement

### Testing

The classification test suite covers six scenarios:

1. Payment failure
2. Database failure
3. Service timeout
4. Tool failure
5. Unknown failure
6. Conflicting signals

### Current Limitation

The classifier is deterministic and rule-based. It does not independently establish root causes or provide LLM-based reasoning.