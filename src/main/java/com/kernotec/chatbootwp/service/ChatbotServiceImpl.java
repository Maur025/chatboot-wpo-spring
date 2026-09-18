package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import com.kernotec.chatbootwp.config.ChatbotClientConfigProperties;
import jakarta.annotation.PostConstruct;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.messages.Message;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ChatbotServiceImpl implements ChatbotService {

    private final ChatbotClientConfigProperties chatbotConfigProps;
    private final ClientUsageSelector clientUsageSelector;
    private final CustomChatMemory customChatMemory;

    @Value("classpath:prompts/instructions.st")
    private Resource instructionsPrompt;

    private PromptTemplate instructionsTemplate;

    @PostConstruct
    void init() {
        instructionsTemplate = PromptTemplate.builder()
            .resource(instructionsPrompt)
            .build();
    }

    @Override
    public String chat(String query, String fromIdentifier) {
        log.info("Chatting with model: {}", chatbotConfigProps.getMainAiClient());

        String message = instructionsTemplate.render(Map.of("query", query));
        List<Message> history = customChatMemory.get(fromIdentifier);

        try {
            ChatClient chatClient = clientUsageSelector.getChatClient(
                chatbotConfigProps.getMainAiClient());

            return executeChatClient(chatClient, query, message, history);
        } catch (Exception ex) {
            log.warn(
                "Main model [{}] failed. Starting fallback strategy. Cause:{}",
                chatbotConfigProps.getMainAiClient(), ex.getMessage()
            );

            return fallbackOnChatError(query, message, history, ex);
        }
    }

    private String fallbackOnChatError(String query, String message, List<Message> history,
        Exception primaryException)
    {
        List<ClientUsageTypeEnum> fallbackClients = Arrays.stream(ClientUsageTypeEnum.values())
            .filter(clientType -> clientType != chatbotConfigProps.getMainAiClient())
            .toList();

        List<Throwable> suppressedFailures = new ArrayList<>();

        for (ClientUsageTypeEnum clientType : fallbackClients) {
            log.info("Attempting fallback with model: {}", clientType);

            try {
                ChatClient chatClient = clientUsageSelector.getChatClient(clientType);

                return executeChatClient(chatClient, query, message, history);
            } catch (Exception ex) {
                log.error("Fallback model [{}] failed: {}", clientType, ex.getMessage());
                suppressedFailures.add(ex);
            }
        }

        var finalException = new RuntimeException(
            "All AI models (main and fallbacks) failed to process the request.", primaryException);

        suppressedFailures.forEach(finalException::addSuppressed);

        throw finalException;
    }

    private String executeChatClient(ChatClient chatClient, String query, String message,
        List<Message> history)
    {
        return chatClient.prompt(message)
            .messages(history)
            .user(query)
            .call()
            .content();
    }
}
