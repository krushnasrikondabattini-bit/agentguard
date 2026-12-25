
package com.agentguard.dto.dependency;

import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record FailureImpactRequest(

        @NotNull
        UUID executionId

) {}
