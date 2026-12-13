package com.example.aihelpdesk.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionMemoryAdvisor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClient, SessionService chatMemory){
        return chatClient
                .defaultSystem("Summarize the response within 400 words")
                .defaultAdvisors(new SimpleLoggerAdvisor(), SessionMemoryAdvisor.builder(chatMemory).build())
                .build();
    }



}
