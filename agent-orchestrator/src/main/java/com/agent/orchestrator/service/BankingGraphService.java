package com.agent.orchestrator.service;
 

import java.util.Map;

import org.bsc.langgraph4j.CompiledGraph;
import org.bsc.langgraph4j.GraphInput;
import org.bsc.langgraph4j.RunnableConfig;
import org.bsc.langgraph4j.state.AgentState;
import org.springframework.stereotype.Service;

import com.agent.orchestrator.dto.request.ChatRequest;
import com.agent.orchestrator.memory.ConversationMemoryService;
import com.agent.orchestrator.state.BankingAgentState;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service  
@Slf4j 
@RequiredArgsConstructor 
public class BankingGraphService {

        private final CompiledGraph<BankingAgentState> bankingGraph;
        private final ConversationMemoryService conversationMemoryService;
    
    public BankingAgentState  execute(ChatRequest request) {
           // Step 1: Conversation ID create  
           String conversationId = conversationMemoryService.createConversationId(request.userId(), request.sessionId());

            // Step 2: Redis se previous conversation read
            String chatHistory = conversationMemoryService.getConversationData(conversationId); // Placeholder for actual memory retrieval logic
        
            Map<String,Object> initData = Map.of(
                "userId", request.userId(),
                "sessionId", request.sessionId(),
                "message", request.message(),
                "conversationHistory", chatHistory
            );
       
            // Step 3: Execute the bankingGraph with the initial data and return the updated state
            // RunnableConfig LangGraph4j ka runtime configuration object hai. Ismein
            RunnableConfig runnableConfig = RunnableConfig.builder()
                    .threadId(conversationId) //LangGraph ko batata hai ki ye execution kis conversation/workflow se belong karta hai.
                    .recursionLimit(10) //Ek graph execution mein maximum kitne iterations allow hain, ye control karta hai.
                    .build();

            BankingAgentState result = bankingGraph.invoke(GraphInput.args(initData), runnableConfig).
            orElseThrow(() -> new IllegalStateException( "LangGraph returned no result"));
       
        // 5. Save the conversation to Redis
        conversationMemoryService.save(
                conversationId,
                request.message(),
                result.getFinalResponse()
        ); 
            return result;
    }
    
}
