
package com.agentguard.dto.execution;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ExecutionCompleteRequest(

        @NotBlank(message = "Output data is required")
        @Size(max = 10000, message = "Output data must not exceed 10000 characters")
        String outputData

) {}
