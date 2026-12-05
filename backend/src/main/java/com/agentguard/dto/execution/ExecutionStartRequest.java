
package com.agentguard.dto.execution;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ExecutionStartRequest(

        @NotBlank(message = "Input data is required")
        @Size(max = 10000, message = "Input data must not exceed 10000 characters")
        String inputData

) {}
