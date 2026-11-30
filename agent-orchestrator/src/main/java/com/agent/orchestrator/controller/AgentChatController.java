package com.agent.orchestrator.controller;

import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.agent.orchestrator.dto.request.ChatRequest;
import com.agent.orchestrator.dto.response.ChatResult;
import com.agent.orchestrator.service.BankingGraphService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/agent")
@RequiredArgsConstructor
public class AgentChatController {

        private final BankingGraphService bankingGraphService;

     @PostMapping("/chat")
    public ChatResult chat(
            @Valid @RequestBody ChatRequest request)
            throws Exception {
                    var bankingStateResult = bankingGraphService.execute(request);
                return new ChatResult(bankingStateResult.getSelectedAgent(),
                bankingStateResult.getFinalResponse());
}
}
