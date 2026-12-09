
from typing import Any, TypedDict


class InvestigationState(TypedDict, total=False):

    # Original incident information
    request: dict[str, Any]

    # Evidence analysis
    evidence_summary: str
    evidence_quality: str
    missing_evidence: list[str]

    # Classification results
    failure_category: str
    classification_score: int
    classification_strength: str
    matched_signals: list[str]
    conflicting_signals: bool

    # Investigation results
    findings: list[dict[str, str]]
    recommendations: list[str]

    # Human review
    requires_human_review: bool

    # Final response
    response: dict[str, Any]
