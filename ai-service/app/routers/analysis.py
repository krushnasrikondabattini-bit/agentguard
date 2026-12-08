
from fastapi import APIRouter

from app.schemas.analysis import (
    InvestigationRequest,
    InvestigationResponse,
)
from app.services.investigator import analyze_incident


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
    return analyze_incident(request)
