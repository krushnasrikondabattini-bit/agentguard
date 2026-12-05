
package com.agentguard.dto.execution;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ExecutionFailRequest(

        @NotBlank(message = "Error message is required")
        @Size(max = 5000, message = "Error message must not exceed 5000 characters")
        String errorMessage

) {}
