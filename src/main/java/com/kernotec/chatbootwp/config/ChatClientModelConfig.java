package com.kernotec.chatbootwp.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ChatClientModelConfig {

    @Bean("geminiClient")
    public ChatClient geminiClient(GoogleGenAiChatModel chatModel) {
        return ChatClient.builder(chatModel)
            .build();
    }

    @Bean("ollamaClient")
    public ChatClient ollamaClient(OllamaChatModel chatModel) {
        return ChatClient.builder(chatModel)
            .build();
    }

    @Bean("openAiClient")
    public ChatClient openAiClient(OpenAiChatModel chatModel) {
        return ChatClient.builder(chatModel)
            .build();
    }
}
