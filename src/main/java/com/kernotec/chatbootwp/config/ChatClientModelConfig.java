package com.kernotec.chatbootwp.config;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
public class ChatClientModelConfig {

    @Value("classpath:prompts/system-prompt.st")
    private Resource systemPromptResource;

    @Bean("geminiClient")
    public ChatClient geminiClient(GoogleGenAiChatModel chatModel) throws IOException {
        return ChatClient.builder(chatModel)
            .defaultSystem(systemPromptResource.getContentAsString(StandardCharsets.UTF_8))
            .build();
    }

    @Bean("ollamaClient")
    public ChatClient ollamaClient(OllamaChatModel chatModel) throws IOException {
        return ChatClient.builder(chatModel)
            .defaultSystem(systemPromptResource.getContentAsString(StandardCharsets.UTF_8))
            .build();
    }

    @Bean("openAiClient")
    public ChatClient openAiClient(OpenAiChatModel chatModel) throws IOException {
        return ChatClient.builder(chatModel)
            .defaultSystem(systemPromptResource.getContentAsString(StandardCharsets.UTF_8))
            .build();
    }
}
