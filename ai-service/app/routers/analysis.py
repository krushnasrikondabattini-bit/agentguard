
from fastapi import APIRouter

from app.schemas.analysis import (
    InvestigationRequest,
    InvestigationResponse,
)

from app.workflow.graph import investigation_graph


router = APIRouter(
    prefix="/api/v1/analysis",
    tags=["Investigation Analysis"],
)


@router.post(
    "/investigate",
    response_model=InvestigationResponse,
)
def investigate_incident(
    request: InvestigationRequest,
):

    initial_state = {
        "request": request.model_dump()
    }

    # Execute the LangGraph investigation workflow

    result = investigation_graph.invoke(initial_state)

    # Return the final investigation report

    return result["response"]
