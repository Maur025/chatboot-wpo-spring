package com.kernotec.chatbootwp.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.times;

import com.kernotec.chatbootwp.UnitTest;
import com.kernotec.chatbootwp.common.enums.ClientUsageTypeEnum;
import com.kernotec.chatbootwp.config.ChatbotClientConfigProperties;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClient.CallResponseSpec;
import org.springframework.ai.chat.client.ChatClient.ChatClientRequestSpec;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.test.util.ReflectionTestUtils;

class ChatbotServiceImplTests extends UnitTest {

    private static final String QUERY = "No pasaron por mi ruta esta mañana";
    private static final String MODEL = "gemini-2.0-flash";
    private static final String RENDERED_PROMPT = "Mensaje del cliente: \"No pasaron por mi ruta\"";
    private static final String RESPONSE = "Gracias por contactarnos, un asesor se comunicará con usted.";

    @Mock
    private ChatClient geminiClient;

    @Mock
    private ChatClientRequestSpec chatClientRequestSpec;

    @Mock
    private CallResponseSpec callResponseSpec;

    @Mock
    private PromptTemplate instructionsTemplate;

    @Mock
    private ChatbotClientConfigProperties chatbotConfigProps;

    @Mock
    private ClientUsageSelector clientUsageSelector;

    @Mock
    private CustomChatMemory customChatMemory;

    @InjectMocks
    private ChatbotServiceImpl chatbotService;

    static Stream<Arguments> queries() {
        return Stream.of(
            Arguments.of("Hola"),
            Arguments.of("Tengo una denuncia: el chofer no respetó el horario de la ruta 10"),
            Arguments.of("¿Qué servicios ofrecen?"),
            Arguments.of("Me gustaría sugerir una mejora en el servicio."), Arguments.of(""),
            Arguments.of("   "), Arguments.of("Consulta muy larga ".repeat(500) + "fin.")
        );
    }

    static Stream<Arguments> models() {
        return Stream.of(
            Arguments.of("gemini-2.0-flash"), Arguments.of("gemini-2.5-pro"),
            Arguments.of((String) null)
        );
    }

    @BeforeEach
    void setUpChatbotService() {
        ReflectionTestUtils.setField(chatbotService, "instructionsTemplate", instructionsTemplate);
        given(instructionsTemplate.render(any())).willReturn(RENDERED_PROMPT);
        given(chatbotConfigProps.getMainAiClient()).willReturn(ClientUsageTypeEnum.GEMINI);
        given(clientUsageSelector.getChatClient(ClientUsageTypeEnum.GEMINI)).willReturn(geminiClient);
        given(customChatMemory.get(any())).willReturn(List.of());
        given(geminiClient.prompt(any(String.class))).willReturn(chatClientRequestSpec);
        given(chatClientRequestSpec.messages(anyList())).willReturn(chatClientRequestSpec);
        given(chatClientRequestSpec.user(any(String.class))).willReturn(chatClientRequestSpec);
        given(chatClientRequestSpec.call()).willReturn(callResponseSpec);
        given(callResponseSpec.content()).willReturn(RESPONSE);
    }

    @Nested
    class Chat {

        @Nested
        class ShouldReturnContent {

            @Test
            void givenValidQueryAndModel_thenReturnsContent() {
                // given
                // when
                String result = chatbotService.chat(QUERY, "FROM");

                // then
                assertThat(result).isEqualTo(RESPONSE);
                then(instructionsTemplate).should(times(1))
                    .render(eq(Map.of("query", QUERY)));
                then(geminiClient).should(times(1))
                    .prompt(RENDERED_PROMPT);
                then(chatClientRequestSpec).should(times(1))
                    .call();
                then(callResponseSpec).should(times(1))
                    .content();
            }

            @ParameterizedTest
            @MethodSource("com.kernotec.chatbootwp.service.ChatbotServiceImplTests#queries")
            void givenAnyQuery_thenRendersAndSendsPrompt(String query) {
                // given
                // when
                String result = chatbotService.chat(query, "FROM");

                // then
                assertThat(result).isEqualTo(RESPONSE);
                then(instructionsTemplate).should(times(1))
                    .render(eq(Map.of("query", query)));
                then(geminiClient).should(times(1))
                    .prompt(RENDERED_PROMPT);
            }

            @ParameterizedTest
            @MethodSource("com.kernotec.chatbootwp.service.ChatbotServiceImplTests#models")
            void givenAnyModel_thenChatsNormally(String model) {
                // given
                // when
                String result = chatbotService.chat(QUERY, "FROM");

                // then
                assertThat(result).isEqualTo(RESPONSE);
                then(geminiClient).should(times(1))
                    .prompt(RENDERED_PROMPT);
            }
        }

        @Nested
        class ShouldReturnNull {

            @Test
            void givenNullResponseContent_thenReturnsNull() {
                // given
                given(callResponseSpec.content()).willReturn(null);

                // when
                String result = chatbotService.chat(QUERY, "FROM");

                // then
                assertThat(result).isNull();
            }
        }

        @Nested
        class ShouldThrowNullPointerException {

            @Test
            void givenNullQuery_thenThrows() {
                // given
                String query = null;

                // when & then
                assertThatThrownBy(() -> chatbotService.chat(query, "FROM")).isInstanceOf(
                    NullPointerException.class);
                then(instructionsTemplate).should(org.mockito.Mockito.never())
                    .render(any());
            }
        }
    }
}