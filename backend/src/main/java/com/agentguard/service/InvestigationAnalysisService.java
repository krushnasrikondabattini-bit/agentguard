
package com.agentguard.service;

import com.agentguard.dto.analysis.InvestigationAnalysisRequest;
import com.agentguard.dto.analysis.InvestigationAnalysisResponse;

import org.springframework.stereotype.Service;

@Service
public class InvestigationAnalysisService {

    private final PythonInvestigationClient pythonClient;

    public InvestigationAnalysisService(
            PythonInvestigationClient pythonClient
    ) {
        this.pythonClient = pythonClient;
    }

    public InvestigationAnalysisResponse analyzeIncident(
            InvestigationAnalysisRequest request
    ) {

        return pythonClient.investigate(request);
    }
}
