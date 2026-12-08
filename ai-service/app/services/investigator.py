
from app.schemas.analysis import (
    InvestigationRequest,
    InvestigationResponse,
    InvestigationFinding,
)


def analyze_incident(
    request: InvestigationRequest,
) -> InvestigationResponse:

    findings = []
    recommendations = []

    error_text = (request.errorMessage or "").lower()
    incident_text = (
        (request.incidentTitle or "") + " " +
        (request.incidentDescription or "")
    ).lower()

    combined_text = error_text + " " + incident_text

    failure_category = "UNKNOWN"

    # Rule 1: Payment-related failures
    if "payment" in combined_text:
        failure_category = "PAYMENT_FAILURE"

        findings.append(
            InvestigationFinding(
                category="PAYMENT_FAILURE",
                explanation=(
                    "The incident contains payment-related information. "
                    "The exact transaction outcome must be verified."
                ),
            )
        )

        recommendations.append(
            "Verify the payment status with the payment provider "
            "before considering any further transaction."
        )

        recommendations.append(
            "Check transaction identifiers and idempotency records."
        )

    # Rule 2: Timeout failures
    elif "timeout" in combined_text or "timed out" in combined_text:
        failure_category = "SERVICE_TIMEOUT"

        findings.append(
            InvestigationFinding(
                category="SERVICE_TIMEOUT",
                explanation=(
                    "The recorded error indicates that a service "
                    "did not respond within the expected time."
                ),
            )
        )

        recommendations.append(
            "Inspect service availability, response times, "
            "and timeout configuration."
        )

    # Rule 3: Database failures
    elif (
        "database" in combined_text
        or "sql" in combined_text
        or "postgres" in combined_text
    ):
        failure_category = "DATABASE_FAILURE"

        findings.append(
            InvestigationFinding(
                category="DATABASE_FAILURE",
                explanation=(
                    "The incident contains database-related "
                    "failure information."
                ),
            )
        )

        recommendations.append(
            "Inspect database connectivity, query errors, "
            "and database service health."
        )

    # Rule 4: Tool failures
    elif "tool" in combined_text or "api" in combined_text:
        failure_category = "TOOL_OR_API_FAILURE"

        findings.append(
            InvestigationFinding(
                category="TOOL_OR_API_FAILURE",
                explanation=(
                    "The incident may involve a tool or API "
                    "integration failure."
                ),
            )
        )

        recommendations.append(
            "Inspect the affected tool call, API response, "
            "and associated execution events."
        )

    # Fallback when no rule matches
    else:
        findings.append(
            InvestigationFinding(
                category="INSUFFICIENT_INFORMATION",
                explanation=(
                    "The available incident information does not "
                    "match a supported failure pattern."
                ),
            )
        )

        recommendations.append(
            "Collect additional logs, execution events, "
            "and service responses before classifying the failure."
        )

    # Additional evidence check
    if not request.events and not request.evidence:
        recommendations.append(
            "Collect execution events and incident evidence "
            "to improve the investigation."
        )

    # Payment incidents always require human review.
    # Other incidents also remain subject to human review.
    return InvestigationResponse(
        incidentId=request.incidentId,
        analysisStatus="COMPLETED",
        failureCategory=failure_category,
        findings=findings,
        recommendations=recommendations,
        requiresHumanReview=True,
    )
