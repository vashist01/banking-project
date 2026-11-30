package com.agent.orchestrator.agents;

import java.util.Map;

import org.springframework.stereotype.Component;

import com.agent.orchestrator.state.BankingAgentState;

import lombok.RequiredArgsConstructor;
@Component 
@RequiredArgsConstructor 
public class SupervisorAgent {

    private LlmService llmService;
    
    public Map<String, Object> execute(BankingAgentState bankingAgentState) {

        
        // TODO Auto-generated method stub
        String systemPrompt = """
            You are the Supervisor Agent of a banking AI platform.

            Analyze the user's request and select the correct agent.

            Available agents:

            ACCOUNT_AGENT
            TRANSACTION_AGENT
            WEATHER_AGENT
            RAG_AGENT
            APPROVAL_AGENT
            MULTI_AGENT
            UNKNOWN_AGENT

            Rules:

            1. Account balance or account details:
               ACCOUNT_AGENT

            2. Transaction history or payment status:
               TRANSACTION_AGENT

               
            3. Weather:
               WEATHER_AGENT

            4. Banking policies and FAQs:
               RAG_AGENT

            5. Money transfer and approval status:
               APPROVAL_AGENT

            6. Multiple independent requests:
               MULTI_AGENT

            7. Unrecognized request:
               UNKNOWN_AGENT

            Return ONLY the agent name.
            Never execute banking transactions yourself.
            Never bypass authentication or authorization.
            """;

        String prompt = """
            Conversation history:
            %s

            Current user request:
            %s
            """.formatted(conversationHistory, message);

        return llmService.generate(systemPrompt, prompt)
                .trim()
                .toUpperCase();
    }
}