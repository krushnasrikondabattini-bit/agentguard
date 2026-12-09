
from app.workflow.graph import investigation_graph


test_cases = [

    {
        "name": "Payment Failure",
        "request": {
            "incidentId": "test-payment-001",
            "incidentTitle": "Payment workflow failed",
            "incidentDescription": "Payment processing failed.",
            "severity": "HIGH",
            "agentName": "Payment Agent",
            "framework": "LangGraph",
            "executionStatus": "FAILED",
            "errorMessage": "Payment gateway returned an error.",
            "events": [],
            "evidence": [],
        },
        "expected": "PAYMENT_FAILURE",
    },

    {
        "name": "Database Failure",
        "request": {
            "incidentId": "test-database-001",
            "incidentTitle": "Database unavailable",
            "incidentDescription": "Application connection failed.",
            "severity": "HIGH",
            "agentName": "Order Agent",
            "framework": "LangGraph",
            "executionStatus": "FAILED",
            "errorMessage": "PostgreSQL connection refused.",
            "events": [],
            "evidence": [],
        },
        "expected": "DATABASE_FAILURE",
    },

    {
        "name": "Service Timeout",
        "request": {
            "incidentId": "test-timeout-001",
            "incidentTitle": "Service request failed",
            "incidentDescription": "The external service did not respond.",
            "severity": "MEDIUM",
            "agentName": "Service Agent",
            "framework": "LangGraph",
            "executionStatus": "FAILED",
            "errorMessage": "Request timed out.",
            "events": [],
            "evidence": [],
        },
        "expected": "SERVICE_TIMEOUT",
    },

    {
        "name": "Tool Failure",
        "request": {
            "incidentId": "test-tool-001",
            "incidentTitle": "Tool execution failed",
            "incidentDescription": "External integration failed.",
            "severity": "HIGH",
            "agentName": "Tool Agent",
            "framework": "LangGraph",
            "executionStatus": "FAILED",
            "errorMessage": "Tool failure during execution.",
            "events": [],
            "evidence": [],
        },
        "expected": "TOOL_OR_API_FAILURE",
    },

    {
        "name": "Unknown Failure",
        "request": {
            "incidentId": "test-unknown-001",
            "incidentTitle": "Workflow failed",
            "incidentDescription": "Unexpected execution problem.",
            "severity": "LOW",
            "agentName": "General Agent",
            "framework": "LangGraph",
            "executionStatus": "FAILED",
            "errorMessage": "",
            "events": [],
            "evidence": [],
        },
        "expected": "UNKNOWN",
    },

    {
        "name": "Conflicting Signals",
        "request": {
            "incidentId": "test-conflict-001",
            "incidentTitle": "Payment database failure",
            "incidentDescription": "Payment transaction processing failed.",
            "severity": "HIGH",
            "agentName": "Order Agent",
            "framework": "LangGraph",
            "executionStatus": "FAILED",
            "errorMessage": "Payment database connection failed.",
            "events": [],
            "evidence": [],
        },
        "expected": "UNKNOWN",
    },
]


print("\nAGENTGUARD CLASSIFICATION TESTS")
print("--------------------------------")

passed = 0

for test in test_cases:

    result = investigation_graph.invoke({
        "request": test["request"]
    })

    actual = result["response"]["failureCategory"]

    expected = test["expected"]

    success = actual == expected

    if success:
        passed += 1

    print(f"\nTest: {test['name']}")
    print(f"Expected: {expected}")
    print(f"Actual: {actual}")
    print(f"Result: {'PASS' if success else 'FAIL'}")

print("\n--------------------------------")
print(f"Tests passed: {passed}/{len(test_cases)}")
