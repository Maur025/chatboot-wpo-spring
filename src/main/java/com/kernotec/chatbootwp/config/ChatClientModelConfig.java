package com.kernotec.chatbootwp.config;

import com.kernotec.chatbootwp.tools.CompanyContactResponseTool;
import com.kernotec.chatbootwp.tools.CompanyResponseTool;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.Resource;

@Configuration
@RequiredArgsConstructor
public class ChatClientModelConfig {

  private final CompanyResponseTool companyResponseTool;
  private final CompanyContactResponseTool companyContactResponseTool;

  @Value("classpath:prompts/system-prompt.st")
  private Resource systemPromptResource;

  @Bean("geminiClient")
  public ChatClient geminiClient(GoogleGenAiChatModel chatModel) throws IOException {
    return ChatClient.builder(chatModel)
      .defaultSystem(getSystemPrompt())
      .defaultTools(companyResponseTool, companyContactResponseTool)
      .build();
  }

  @Bean("ollamaClient")
  public ChatClient ollamaClient(OllamaChatModel chatModel) throws IOException {
    return ChatClient.builder(chatModel)
      .defaultSystem(getSystemPrompt())
      .defaultTools(getTools())
      .build();
  }

  @Bean("openAiClient")
  public ChatClient openAiClient(OpenAiChatModel chatModel) throws IOException {
    return ChatClient.builder(chatModel)
      .defaultSystem(getSystemPrompt())
      .defaultTools(companyResponseTool, companyContactResponseTool)
      .build();
  }

  private String getSystemPrompt() throws IOException {
    return systemPromptResource.getContentAsString(StandardCharsets.UTF_8)
      .replace(
        "{currentDate}", LocalDate.now()
          .toString()
      );
  }

  private Object[] getTools() {
    return new Object[]{companyResponseTool, companyContactResponseTool};
  }
}
