package com.agentguard.controller;

import com.agentguard.dto.replay.ExecutionReplayResponse;
import com.agentguard.service.ExecutionReplayService;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/executions")
public class ExecutionReplayController {

    private final ExecutionReplayService replayService;

    public ExecutionReplayController(
            ExecutionReplayService replayService) {
        this.replayService = replayService;
    }

    @GetMapping("/{executionId}/replay")
    public ExecutionReplayResponse replayExecution(
            @PathVariable UUID executionId) {

        return replayService.replayExecution(executionId);
    }
}
