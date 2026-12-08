# AgentGuard AI Investigation Service

## Overview

The AgentGuard AI Investigation Service is a Python-based service responsible for analyzing AI agent execution failures.

It is built using FastAPI and communicates through REST APIs.

## Current Features

- Health monitoring endpoint
- Structured investigation input validation
- Rule-based failure classification
- Investigation findings
- Diagnostic recommendations
- Human review requirement

## Technology Stack

- Python
- FastAPI
- Uvicorn
- Pydantic

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/health` | Checks service health |
| POST | `/api/v1/analysis/investigate` | Analyzes an incident |

## Current Failure Categories

- PAYMENT_FAILURE
- SERVICE_TIMEOUT
- DATABASE_FAILURE
- TOOL_OR_API_FAILURE
- UNKNOWN

## Architecture

The Java Spring Boot backend owns application data and incident management. The Python service receives investigation context and returns structured analysis.

## Development Status

Version 0.1.0 – Initial investigation service with deterministic rule-based classification.

## Future Enhancements

- LangGraph investigation workflow
- LLM-based evidence summarization
- Similar incident retrieval
- Root-cause analysis
- Regression test generation
- Integration with the Java backend