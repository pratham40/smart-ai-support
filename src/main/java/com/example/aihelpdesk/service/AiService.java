package com.example.aihelpdesk.service;

import com.example.aihelpdesk.tool.TicketDatabaseTool;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.advisor.SessionMemoryAdvisor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
@Data
public class AiService {

    private final ChatClient chatClient;

    private final TicketDatabaseTool ticketDatabaseTool;

    @Value("classpath:/helpdesk-system.st")
    private Resource systemPrompt;

    public String getResponse(String query,String sessionId){
        return this.chatClient
                .prompt()
                .user(query)
                .system(systemPrompt)

                .advisors(a -> a.param(SessionMemoryAdvisor.SESSION_ID_CONTEXT_KEY,sessionId))
                .tools(ticketDatabaseTool)
                .call()
                .content();
    }
}
