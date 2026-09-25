package com.kernotec.chatbootwp.config;

import com.kernotec.chatbootwp.tools.CompanyContactResponseTool;
import com.kernotec.chatbootwp.tools.CompanyResponseTool;
import com.kernotec.chatbootwp.tools.CompanyServiceResponseTool;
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
  private final CompanyServiceResponseTool companyServiceResponseTool;

  @Value("classpath:prompts/system-prompt.st")
  private Resource systemPromptResource;

  @Bean("geminiClient")
  public ChatClient geminiClient(GoogleGenAiChatModel chatModel) throws IOException {
    return ChatClient.builder(chatModel)
      .defaultSystem(getSystemPrompt())
      .defaultTools(companyResponseTool, companyContactResponseTool, companyServiceResponseTool)
      .build();
  }

  @Bean("ollamaClient")
  public ChatClient ollamaClient(OllamaChatModel chatModel) throws IOException {
    return ChatClient.builder(chatModel)
      .defaultSystem(getSystemPrompt())
      .defaultTools(companyResponseTool, companyContactResponseTool, companyServiceResponseTool)
      .build();
  }

  @Bean("openAiClient")
  public ChatClient openAiClient(OpenAiChatModel chatModel) throws IOException {
    return ChatClient.builder(chatModel)
      .defaultSystem(getSystemPrompt())
      .defaultTools(companyResponseTool, companyContactResponseTool, companyServiceResponseTool)
      .build();
  }

  private String getSystemPrompt() throws IOException {
    return systemPromptResource.getContentAsString(StandardCharsets.UTF_8)
      .replace(
        "{currentDate}", LocalDate.now()
          .toString()
      );
  }
}
