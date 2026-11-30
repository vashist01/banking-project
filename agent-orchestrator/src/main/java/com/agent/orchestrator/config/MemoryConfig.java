package com.agent.orchestrator.config;

import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.memory.repository.redis.RedisChatMemoryRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration 
public class MemoryConfig {
   
    
    /**
     * @param redisChatMemoryRepository
     * @return
     */
    @Bean  //Iska kaam Spring IoC Container mein object create karke register karna hai.
    public ChatMemory chatMemory(RedisChatMemoryRepository redisChatMemoryRepository) { 
            //Redis mein conversation messages store karo aur har conversation ke latest
            // 20 messages memory mein maintain karo
        return  MessageWindowChatMemory.builder()
                .chatMemoryRepository(redisChatMemoryRepository)
                .maxMessages(20)
                .build();
    }
}
