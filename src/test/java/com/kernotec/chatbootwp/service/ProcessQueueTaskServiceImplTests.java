package com.kernotec.chatbootwp.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;

import com.kernotec.chatbootwp.UnitTest;
import com.kernotec.chatbootwp.common.enums.MetaMessageTypeEnum;
import com.kernotec.chatbootwp.jpa.service.MessageService;
import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.web.client.WhatsappClientService;
import com.kernotec.chatbootwp.web.client.dto.request.WhatsappMessageRequest;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;

class ProcessQueueTaskServiceImplTests extends UnitTest {

    private static final String FROM = "5511999999999";
    private static final String FROM_USER_ID = "user-1";
    private static final String WAM_ID = "wamid-1";
    private static final String TIMESTAMP = "1234567890";
    private static final MetaMessageTypeEnum TYPE = MetaMessageTypeEnum.text;
    private static final String BODY = "Hello World";
    private static final String CHATBOT_RESPONSE = "Chatbot response";

    @Mock
    private WhatsappClientService whatsappClientService;

    @Mock
    private ChatbotService chatbotService;

    @Mock
    private ChatMessageService chatMessageService;

    @Mock
    private MessageService messageService;

    @InjectMocks
    private ProcessQueueTaskServiceImpl processQueueTaskService;

    static Stream<Arguments> invalidBodyCases() {
        return Stream.of(Arguments.of((String) null), Arguments.of(""));
    }

    @BeforeEach
    void setUpChatbot() {
        given(chatbotService.chat(any(), any())).willReturn(CHATBOT_RESPONSE);
        given(messageService.findByWamId(any())).willReturn(Optional.empty());
        given(whatsappClientService.sendTextMessage(any(), any())).willReturn(
            WhatsappMessageRequest.createTextMessage(FROM, CHATBOT_RESPONSE));
    }

    @Nested
    class ProcessTask {

        @Nested
        class ShouldSkipProcessing {

            @ParameterizedTest
            @MethodSource(
                "com.kernotec.chatbootwp.service.ProcessQueueTaskServiceImplTests#invalidBodyCases")
            void givenInvalidBody_thenSkipsProcessing(String body) {
                // given
                TaskQueueDto task = TaskQueueDto.builder()
                    .from(FROM)
                    .fromUserId(FROM_USER_ID)
                    .wamId(WAM_ID)
                    .timestamp(TIMESTAMP)
                    .type(TYPE)
                    .body(body)
                    .build();

                // when
                processQueueTaskService.processTask(task);

                // then
                then(whatsappClientService).should(never())
                    .markMessageAsReadAndTyping(any());
                then(whatsappClientService).should(never())
                    .sendTextMessage(any(), any());
                then(chatbotService).should(never())
                    .chat(any(), any());
            }
        }

        @Nested
        class ShouldProcessTask {

            @Test
            void givenValidTask_thenMarksAsReadSendsResponse() {
                // given
                TaskQueueDto task = TaskQueueDto.builder()
                    .from(FROM)
                    .fromUserId(FROM_USER_ID)
                    .wamId(WAM_ID)
                    .timestamp(TIMESTAMP)
                    .type(TYPE)
                    .body(BODY)
                    .build();

                // when
                processQueueTaskService.processTask(task);

                // then
                then(whatsappClientService).should(times(1))
                    .markMessageAsReadAndTyping(WAM_ID);
                then(chatbotService).should(times(1))
                    .chat(BODY, FROM);
                then(whatsappClientService).should(times(1))
                    .sendTextMessage(FROM, CHATBOT_RESPONSE);
            }

            @Test
            void givenValidTask_thenPassesCorrectArgumentsToChatbot() {
                // given
                TaskQueueDto task = TaskQueueDto.builder()
                    .from(FROM)
                    .fromUserId(FROM_USER_ID)
                    .wamId(WAM_ID)
                    .timestamp(TIMESTAMP)
                    .type(TYPE)
                    .body("What is the weather?")
                    .build();

                // when
                processQueueTaskService.processTask(task);

                // then
                then(chatbotService).should(times(1))
                    .chat(eq("What is the weather?"), eq(FROM));
            }

            @Test
            void givenValidTask_thenSendsChatbotResponseToCorrectRecipient() {
                // given
                String customResponse = "Custom response";
                given(chatbotService.chat(any(), any())).willReturn(customResponse);

                TaskQueueDto task = TaskQueueDto.builder()
                    .from(FROM)
                    .fromUserId(FROM_USER_ID)
                    .wamId(WAM_ID)
                    .timestamp(TIMESTAMP)
                    .type(TYPE)
                    .body(BODY)
                    .build();

                // when
                processQueueTaskService.processTask(task);

                // then
                then(whatsappClientService).should(times(1))
                    .sendTextMessage(eq(FROM), eq(customResponse));
            }

            @Test
            void givenValidTask_thenMarkAsReadBeforeSendingMessage() {
                // given
                TaskQueueDto task = TaskQueueDto.builder()
                    .from(FROM)
                    .fromUserId(FROM_USER_ID)
                    .wamId(WAM_ID)
                    .timestamp(TIMESTAMP)
                    .type(TYPE)
                    .body(BODY)
                    .build();

                // when
                processQueueTaskService.processTask(task);

                // then
                then(whatsappClientService).should(times(1))
                    .markMessageAsReadAndTyping(WAM_ID);
                then(chatbotService).should(times(1))
                    .chat(BODY, FROM);
                then(whatsappClientService).should(times(1))
                    .sendTextMessage(FROM, CHATBOT_RESPONSE);
            }
        }
    }
}
