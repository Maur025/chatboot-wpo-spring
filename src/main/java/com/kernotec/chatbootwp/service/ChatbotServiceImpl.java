package com.kernotec.chatbootwp.service;

import jakarta.annotation.PostConstruct;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class ChatbotServiceImpl implements ChatbotService {

    private final ChatClient geminiClient;

    @Value("classpath:prompts/instructions.st")
    private Resource instructionsPrompt;

    private PromptTemplate instructionsTemplate;

    public ChatbotServiceImpl(ChatClient geminiClient) {
        this.geminiClient = geminiClient;
    }

    @PostConstruct
    void init() {
        instructionsTemplate = PromptTemplate.builder()
            .resource(instructionsPrompt)
            .build();
    }

    @Override
    public String chat(String query, String model) {
        log.info("Chatting with model: {}", model);
        String message = instructionsTemplate.render(Map.of("query", query));

        return geminiClient.prompt(message)
            .call()
            .content();
    }
}
