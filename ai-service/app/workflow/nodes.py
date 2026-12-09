
from app.workflow.state import InvestigationState


# ============================================================
# FAILURE SIGNALS
# ============================================================

FAILURE_SIGNALS = {

    "PAYMENT_FAILURE": [
        "payment",
        "transaction",
        "payment gateway",
        "payment provider",
    ],

    "SERVICE_TIMEOUT": [
        "timeout",
        "timed out",
        "response deadline",
        "request deadline",
    ],

    "DATABASE_FAILURE": [
        "database",
        "postgres",
        "postgresql",
        "sql",
        "database connection",
    ],

    "TOOL_OR_API_FAILURE": [
        "api error",
        "api failure",
        "tool failure",
        "tool call failed",
        "integration failure",
    ],
}


# ============================================================
# NODE 1: EVIDENCE ANALYSIS
# ============================================================

def analyze_evidence(state: InvestigationState):

    request = state["request"]

    events = request.get("events") or []
    evidence = request.get("evidence") or []

    error_message = request.get("errorMessage") or ""
    incident_description = request.get("incidentDescription") or ""

    missing_evidence = []

    if not error_message.strip():
        missing_evidence.append("Error message")

    if not events:
        missing_evidence.append("Execution events")

    if not evidence:
        missing_evidence.append("Incident evidence")

    available_sources = sum([
        bool(error_message.strip()),
        bool(incident_description.strip()),
        bool(events),
        bool(evidence),
    ])

    if available_sources >= 3:
        evidence_quality = "GOOD"

    elif available_sources >= 2:
        evidence_quality = "PARTIAL"

    else:
        evidence_quality = "LIMITED"

    evidence_summary = (
        f"Error message available: {bool(error_message.strip())}. "
        f"Number of execution events: {len(events)}. "
        f"Number of evidence records: {len(evidence)}. "
        f"Evidence quality: {evidence_quality}."
    )

    return {
        "evidence_summary": evidence_summary,
        "evidence_quality": evidence_quality,
        "missing_evidence": missing_evidence,
    }


# ============================================================
# NODE 2: WEIGHTED FAILURE CLASSIFICATION
# ============================================================

def classify_failure(state: InvestigationState):

    request = state["request"]

    source_texts = {

        "incident_title": (
            request.get("incidentTitle") or "",
            2,
        ),

        "incident_description": (
            request.get("incidentDescription") or "",
            1,
        ),

        "error_message": (
            request.get("errorMessage") or "",
            4,
        ),
    }

    events = request.get("events") or []
    evidence = request.get("evidence") or []

    # Add execution event information

    for index, event in enumerate(events):

        source_texts[f"execution_event_{index}"] = (
            (event.get("eventName") or "")
            + " "
            + (event.get("eventDetails") or ""),
            1,
        )

    # Add incident evidence information

    for index, item in enumerate(evidence):

        source_texts[f"incident_evidence_{index}"] = (
            (item.get("title") or "")
            + " "
            + (item.get("details") or ""),
            2,
        )

    # Initialize category scores

    scores = {
        category: 0
        for category in FAILURE_SIGNALS
    }

    matched_signals = []

    # Evaluate signals from every source

    for category, signals in FAILURE_SIGNALS.items():

        for source_name, (source_text, weight) in source_texts.items():

            normalized_text = source_text.lower()

            matches = [
                signal
                for signal in signals
                if signal in normalized_text
            ]

            if matches:

                # Award source weight only once per category
                # within each evidence source.

                scores[category] += weight

                matched_signals.extend(
                    f"{category}: '{signal}' in {source_name}"
                    for signal in matches
                )

    # Rank categories by score

    ranked_categories = sorted(
        scores.items(),
        key=lambda item: item[1],
        reverse=True,
    )

    highest_category, highest_score = ranked_categories[0]

    second_score = ranked_categories[1][1]

    # Detect competing failure signals

    conflicting_signals = (
        highest_score > 0 and second_score > 0
    )

    score_difference = highest_score - second_score

    # Avoid classification when evidence is weak
    # or competing categories have similar scores.

    if highest_score < 2 or score_difference <= 1:

        failure_category = "UNKNOWN"
        classification_strength = "LOW"

    else:

        failure_category = highest_category

        if highest_score >= 5:
            classification_strength = "HIGH"

        else:
            classification_strength = "MODERATE"

    # Keep only signals supporting the selected category.

    selected_signals = [
        signal
        for signal in matched_signals
        if signal.startswith(failure_category + ":")
    ]

    return {
        "failure_category": failure_category,
        "classification_score": highest_score,
        "classification_strength": classification_strength,
        "matched_signals": selected_signals,
        "conflicting_signals": conflicting_signals,
    }


# ============================================================
# NODE 3: ROOT-CAUSE INVESTIGATION
# ============================================================

def investigate_root_cause(state: InvestigationState):

    category = state["failure_category"]

    explanations = {

        "PAYMENT_FAILURE": (
            "Payment-related failure signals were identified. "
            "The actual transaction outcome and underlying cause "
            "must be independently verified."
        ),

        "SERVICE_TIMEOUT": (
            "Timeout-related signals were identified. "
            "Additional service logs and response timings are "
            "needed to establish the underlying cause."
        ),

        "DATABASE_FAILURE": (
            "Database-related failure signals were identified. "
            "Database logs, connection details and query information "
            "are needed for further investigation."
        ),

        "TOOL_OR_API_FAILURE": (
            "Tool or API-related failure signals were identified. "
            "The relevant tool response and execution logs "
            "require further inspection."
        ),

        "UNKNOWN": (
            "The available evidence is insufficient or ambiguous. "
            "Additional information is required before assigning "
            "a failure category."
        ),
    }

    explanation = explanations[category]

    explanation += (
        f" Classification strength: "
        f"{state.get('classification_strength', 'LOW')}."
    )

    finding = {
        "category": category,
        "explanation": explanation,
    }

    return {
        "findings": [finding]
    }


# ============================================================
# NODE 4: RECOMMENDATION GENERATION
# ============================================================

def generate_recommendations(state: InvestigationState):

    category = state["failure_category"]

    recommendation_map = {

        "PAYMENT_FAILURE": [
            "Verify the payment status with the payment provider.",
            "Check transaction identifiers and idempotency records.",
            "Do not repeat an uncertain transaction until its status is verified.",
        ],

        "SERVICE_TIMEOUT": [
            "Inspect service availability and response times.",
            "Review timeout configuration and relevant service logs.",
            "Check whether dependent services were available.",
        ],

        "DATABASE_FAILURE": [
            "Inspect database connectivity and service health.",
            "Review database logs and connection configuration.",
            "Investigate recent query and database errors.",
        ],

        "TOOL_OR_API_FAILURE": [
            "Inspect the affected tool call and API response.",
            "Review integration logs and execution events.",
        ],

        "UNKNOWN": [
            "Collect additional execution logs and error information.",
            "Inspect the incident timeline and affected components.",
            "Gather further evidence before assigning a failure category.",
        ],
    }

    recommendations = recommendation_map[category].copy()

    missing_evidence = state.get("missing_evidence", [])

    if missing_evidence:

        recommendations.append(
            "Collect missing investigation information: "
            + ", ".join(missing_evidence)
            + "."
        )

    if state.get("conflicting_signals"):

        recommendations.append(
            "Investigate the competing failure signals before "
            "confirming the primary failure category."
        )

    return {
        "recommendations": recommendations
    }


# ============================================================
# NODE 5: INVESTIGATION REPORT GENERATION
# ============================================================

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
