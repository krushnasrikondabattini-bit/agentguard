# AgentGuard

### AI Agent Incident Investigation & Recovery Platform

AgentGuard is an AI-agent reliability platform designed to help engineering teams investigate failures, understand their impact across connected agent workflows, reproduce execution issues and perform human-approved recovery.

## Problem

Modern applications increasingly use multiple AI agents to perform interconnected tasks. When one agent fails, downstream operations may become incomplete, inconsistent or uncertain.

Traditional execution monitoring provides visibility into errors and traces, but developers also need tools to investigate failures, analyze dependencies, reproduce incidents and verify recovery.

## Solution

AgentGuard provides:

- AI-agent execution monitoring
- Evidence-based failure investigation
- Multi-agent dependency impact analysis
- Historical execution replay
- Regression test generation
- Recovery recommendations
- Human-approved recovery
- Post-recovery verification

## Signature Feature

**Multi-Agent Failure Propagation & Recovery Engine**

Identifies how one agent's failure affects connected agents and business operations, then recommends a safe, human-approved recovery sequence.

## Technology Stack

- Java and Spring Boot
- Python and FastAPI
- LangGraph
- React and TypeScript
- PostgreSQL and pgvector
- OpenTelemetry
- Open Policy Agent
- Docker

## Architecture

Java Spring Boot manages the core platform, incident lifecycle, dependency analysis, approvals and recovery orchestration.

Python and LangGraph provide AI-powered investigation and diagnostic recommendations.

## Development Status

Currently in the foundation and integration setup phase.

## Project Goal

Build a deployable, tested AI-agent incident investigation and recovery product with measurable performance evidence.