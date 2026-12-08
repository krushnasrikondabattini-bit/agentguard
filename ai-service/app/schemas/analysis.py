
from pydantic import BaseModel, Field
from typing import Optional


class InvestigationEvent(BaseModel):
    eventType: str
    eventName: str
    eventDetails: Optional[str] = None


class InvestigationEvidence(BaseModel):
    evidenceType: str
    title: str
    details: Optional[str] = None


class InvestigationRequest(BaseModel):
    incidentId: str
    incidentTitle: str
    incidentDescription: Optional[str] = None
    severity: str

    agentName: str
    framework: Optional[str] = None

    executionStatus: str
    errorMessage: Optional[str] = None

    events: list[InvestigationEvent] = Field(default_factory=list)
    evidence: list[InvestigationEvidence] = Field(default_factory=list)


class InvestigationFinding(BaseModel):
    category: str
    explanation: str


class InvestigationResponse(BaseModel):
    incidentId: str
    analysisStatus: str
    failureCategory: str
    findings: list[InvestigationFinding]
    recommendations: list[str]
    requiresHumanReview: bool
