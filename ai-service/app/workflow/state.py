
from typing import Any, TypedDict


class InvestigationState(TypedDict, total=False):

    # Original incident information
    request: dict[str, Any]

    # Intermediate investigation results
    evidence_summary: str
    failure_category: str
    findings: list[dict[str, str]]
    recommendations: list[str]

    # Human review requirement
    requires_human_review: bool

    # Final API response
    response: dict[str, Any]
