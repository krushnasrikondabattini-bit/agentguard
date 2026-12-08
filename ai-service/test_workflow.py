
from app.workflow.graph import investigation_graph


test_request = {
    "incidentId": "day11-test-001",
    "incidentTitle": "Payment workflow execution failed",
    "incidentDescription": "The payment workflow failed.",
    "severity": "HIGH",
    "agentName": "Customer Support Agent",
    "framework": "LangGraph",
    "executionStatus": "FAILED",
    "errorMessage": "Payment service timeout",
    "events": [
        {
            "eventType": "EXECUTION_STARTED",
            "eventName": "Payment workflow started",
            "eventDetails": "Payment workflow began processing."
        }
    ],
    "evidence": []
}


initial_state = {
    "request": test_request
}


result = investigation_graph.invoke(initial_state)


print("\nAGENTGUARD LANGGRAPH INVESTIGATION RESULT")
print("----------------------------------------")

print("Incident ID:", result["response"]["incidentId"])

print(
    "Failure Category:",
    result["response"]["failureCategory"]
)

print(
    "Analysis Status:",
    result["response"]["analysisStatus"]
)

print("\nFindings:")

for finding in result["response"]["findings"]:
    print("-", finding["explanation"])

print("\nRecommendations:")

for recommendation in result["response"]["recommendations"]:
    print("-", recommendation)

print(
    "\nHuman Review Required:",
    result["response"]["requiresHumanReview"]
)
