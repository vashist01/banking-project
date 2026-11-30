package com.agent.orchestrator.memory;

import java.util.stream.Collectors;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.stereotype.Service;

import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service 
@RequiredArgsConstructor 
@Slf4j 
public class ConversationMemoryService {

    private final ChatMemory chatMemory;
    
    public String createConversationId(String userId, String sessionId) {
        if(userId == null || userId.isBlank()) {
            throw new IllegalArgumentException("userId cannot be null or blank");
        }
        if(sessionId == null || sessionId.isBlank()) {
            throw new IllegalArgumentException("sessionId cannot be null or blank");
        }
        
        return userId + "-" + sessionId;
    }

    /**
     * @param conversationId
     * @return returns the conversation data for the given conversationId from the chat memory(redisChatMemoryRepository). If the conversationId is null or blank, 
     * it throws an IllegalArgumentException.  
     */
    public String getConversationData(String conversationId) {

        if(conversationId == null || conversationId.isBlank()) {
            throw new IllegalArgumentException("conversationId cannot be null or blank");
        }
        return chatMemory.get(conversationId).stream().map(Object::toString).collect(Collectors.joining("\n"));
                 
    }

    public void save(String conversationId, String message, String finalResponse) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }
    
}
