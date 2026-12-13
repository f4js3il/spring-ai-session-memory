package com.api.springaisessionmemory.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.session.SessionService;
import org.springframework.ai.session.advisor.SessionAdvisors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChatController {

    private final ChatClient chatClient;


    public ChatController(ChatClient.Builder builder, SessionService sessionService) {
        this.chatClient = builder
                            .defaultAdvisors(SessionAdvisors.builder(sessionService).build())
                            .build();
    }

    @GetMapping("/chat/{sessionId}")
    public String chat(@PathVariable String sessionId, @RequestParam String message) {
        return chatClient
                .prompt()
                .user(message)
                .advisors(SessionAdvisors.session(sessionId))
                .call()
                .content();
    }
}
