
from langgraph.graph import StateGraph, START, END

from app.workflow.state import InvestigationState

from app.workflow.nodes import (
    analyze_evidence,
    classify_failure,
    investigate_root_cause,
    generate_recommendations,
    generate_investigation_report,
)


def build_investigation_graph():

    workflow = StateGraph(InvestigationState)

    # Register the five investigation nodes

    workflow.add_node(
        "analyze_evidence",
        analyze_evidence,
    )

    workflow.add_node(
        "classify_failure",
        classify_failure,
    )

    workflow.add_node(
        "investigate_root_cause",
        investigate_root_cause,
    )

    workflow.add_node(
        "generate_recommendations",
        generate_recommendations,
    )

    workflow.add_node(
        "generate_investigation_report",
        generate_investigation_report,
    )

    # Define workflow execution order

    workflow.add_edge(
        START,
        "analyze_evidence",
    )

    workflow.add_edge(
        "analyze_evidence",
        "classify_failure",
    )

    workflow.add_edge(
        "classify_failure",
        "investigate_root_cause",
    )

    workflow.add_edge(
        "investigate_root_cause",
        "generate_recommendations",
    )

    workflow.add_edge(
        "generate_recommendations",
        "generate_investigation_report",
    )

    workflow.add_edge(
        "generate_investigation_report",
        END,
    )

    return workflow.compile()


investigation_graph = build_investigation_graph()
