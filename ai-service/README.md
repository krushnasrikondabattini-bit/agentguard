# AgentGuard AI Investigation Service

## Overview

The AgentGuard AI Investigation Service analyzes AI agent execution failures and generates structured investigation reports.

It uses FastAPI for REST APIs and LangGraph to organize the investigation process into multiple stages.

## Technology Stack

- Python
- FastAPI
- LangGraph
- Pydantic
- Uvicorn

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/health` | Checks service health |
| POST | `/api/v1/analysis/investigate` | Investigates an incident |

## LangGraph Investigation Workflow

The investigation graph contains five nodes:

1. Evidence Analysis
2. Failure Classification
3. Root-Cause Investigation
4. Recommendation Generation
5. Investigation Report Generation

## Current Failure Categories

- PAYMENT_FAILURE
- SERVICE_TIMEOUT
- DATABASE_FAILURE
- TOOL_OR_API_FAILURE
- UNKNOWN

## Current Capabilities

- Structured incident input validation
- Evidence and event inspection
- Rule-based failure classification
- Diagnostic findings
- Investigation recommendations
- Human review requirement
- Multi-stage LangGraph execution

## Architecture

The Java Spring Boot backend remains the authoritative application backend.

The Python service processes investigation context and returns structured findings to its caller.

## Development Status

Version 0.2.0 – Initial LangGraph-based investigation workflow.

**Analysis limitation:** Current investigation nodes use deterministic rules and available incident information. They do not independently prove root causes or use an LLM.

## Future Enhancements

- LLM-based evidence summarization
- Similar incident retrieval
- Improved root-cause investigation
- Multi-agent dependency impact analysis
- Regression test generation
- Java backend integration