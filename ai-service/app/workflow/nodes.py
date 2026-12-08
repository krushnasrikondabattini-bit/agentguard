
from app.workflow.state import InvestigationState


# NODE 1: Evidence Analysis

def analyze_evidence(state: InvestigationState):

    request = state["request"]

    events = request.get("events", [])
    evidence = request.get("evidence", [])

    error_message = request.get("errorMessage") or ""

    evidence_summary = (
        f"Error information: {error_message}. "
        f"Number of execution events: {len(events)}. "
        f"Number of evidence records: {len(evidence)}."
    )

    return {
        "evidence_summary": evidence_summary
    }


# NODE 2: Failure Classification

def classify_failure(state: InvestigationState):

    request = state["request"]

    combined_text = " ".join([
        request.get("incidentTitle") or "",
        request.get("incidentDescription") or "",
        request.get("errorMessage") or "",
        state.get("evidence_summary", ""),
    ]).lower()

    if "payment" in combined_text:
        category = "PAYMENT_FAILURE"

    elif "timeout" in combined_text or "timed out" in combined_text:
        category = "SERVICE_TIMEOUT"

    elif (
        "database" in combined_text
        or "sql" in combined_text
        or "postgres" in combined_text
    ):
        category = "DATABASE_FAILURE"

    elif "tool" in combined_text or "api" in combined_text:
        category = "TOOL_OR_API_FAILURE"

    else:
        category = "UNKNOWN"

    return {
        "failure_category": category
    }


# NODE 3: Root-Cause Investigation

def investigate_root_cause(state: InvestigationState):

    category = state["failure_category"]

    explanations = {

        "PAYMENT_FAILURE": (
            "The incident contains payment-related information. "
            "The actual transaction outcome and underlying cause "
            "have not yet been independently verified."
        ),

        "SERVICE_TIMEOUT": (
            "The recorded information indicates a possible "
            "service response timeout. Additional service logs "
            "are needed to identify the underlying cause."
        ),

        "DATABASE_FAILURE": (
            "The incident contains database-related failure "
            "information. Database logs and connectivity details "
            "are needed to establish the underlying cause."
        ),

        "TOOL_OR_API_FAILURE": (
            "The incident may involve a tool or API integration "
            "failure. The relevant tool response and execution "
            "logs require further inspection."
        ),

        "UNKNOWN": (
            "The available information is insufficient to "
            "classify the incident confidently."
        ),
    }

    finding = {
        "category": category,
        "explanation": explanations[category],
    }

    return {
        "findings": [finding]
    }


# NODE 4: Recommendation Generation

def generate_recommendations(state: InvestigationState):

    category = state["failure_category"]

    recommendation_map = {

        "PAYMENT_FAILURE": [
            "Verify the payment status with the payment provider "
            "before considering any further transaction.",
            "Check transaction identifiers and idempotency records.",
        ],

        "SERVICE_TIMEOUT": [
            "Inspect service availability, response times, "
            "and timeout configuration.",
            "Review the relevant service logs and execution events.",
        ],

        "DATABASE_FAILURE": [
            "Inspect database connectivity, query errors, "
            "and database service health.",
            "Review database logs and connection configuration.",
        ],

        "TOOL_OR_API_FAILURE": [
            "Inspect the affected tool call, API response, "
            "and associated execution events.",
        ],

        "UNKNOWN": [
            "Collect additional logs, execution events, "
            "and service responses before classifying the failure.",
        ],
    }

    recommendations = recommendation_map[category].copy()

    request = state["request"]

    if not request.get("events") and not request.get("evidence"):
        recommendations.append(
            "Collect execution events and incident evidence "
            "to improve the investigation."
        )

    return {
        "recommendations": recommendations
    }


# NODE 5: Investigation Report

def generate_investigation_report(state: InvestigationState):

    request = state["request"]

    response = {
        "incidentId": request["incidentId"],
        "analysisStatus": "COMPLETED",
        "failureCategory": state["failure_category"],
        "findings": state["findings"],
        "recommendations": state["recommendations"],
        "requiresHumanReview": True,
    }

    return {
        "response": response,
        "requires_human_review": True,
    }
