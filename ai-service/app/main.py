
from fastapi import FastAPI

from app.routers.analysis import router as analysis_router


app = FastAPI(
    title="AgentGuard AI Investigation Service",
    description=(
        "AI service for investigating AI agent execution failures."
    ),
    version="0.1.0",
)


@app.get("/health")
def health_check():
    return {
        "application": "AgentGuard AI Service",
        "status": "UP",
        "message": "Python investigation service is running",
    }


app.include_router(analysis_router)
