package com.kernotec.chatbootwp.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;

import com.kernotec.chatbootwp.UnitTest;
import com.kernotec.chatbootwp.common.enums.MetaChangeFieldEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessageTypeEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessagingProductEnum;
import com.kernotec.chatbootwp.common.enums.MetaObjectEnum;
import com.kernotec.chatbootwp.config.WpApiConfigProperties;
import com.kernotec.chatbootwp.queue.QueueTaskPublisher;
import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.rest.dto.request.HandleIncomingWebhookRequest;
import com.kernotec.chatbootwp.rest.dto.request.VerifyWebhookRequest;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpChangeRequest;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpEntryRequest;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpMessageRequest;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpTextRequest;
import com.kernotec.chatbootwp.rest.dto.request.wp.incoming.webhook.WpValueRequest;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

class WhatsappWebhookServiceImplTests extends UnitTest {

    private static final String VERIFY_TOKEN = "test-verify-token";
    private static final String CHALLENGE = "test-challenge-123";

    @Mock
    private WpApiConfigProperties wpApiConfigProperties;

    @Mock
    private QueueTaskPublisher queueTaskPublisher;

    @InjectMocks
    private WhatsappWebhookServiceImpl whatsappWebhookService;

    static Stream<Arguments> invalidVerifyWebhookCases() {
        return Stream.of(
            Arguments.of("subscribe", "wrong-token"),
            Arguments.of("unsubscribe", "test-verify-token"),
            Arguments.of("unsubscribe", "wrong-token"), Arguments.of("", "test-verify-token"),
            Arguments.of("subscribe", "")
        );
    }

    static Stream<Arguments> messageTypesWithNullText() {
        return Stream.of(
            Arguments.of(MetaMessageTypeEnum.image), Arguments.of(MetaMessageTypeEnum.video),
            Arguments.of(MetaMessageTypeEnum.audio), Arguments.of(MetaMessageTypeEnum.sticker),
            Arguments.of(MetaMessageTypeEnum.document)
        );
    }

    @BeforeEach
    void setUpWebhookService() {
        given(wpApiConfigProperties.getWpVerifyToken()).willReturn(VERIFY_TOKEN);
    }

    @Nested
    class VerifyWebhook {

        @Nested
        class ShouldReturnChallenge {

            @Test
            void givenValidRequest_thenReturnsChallenge() {
                // given
                VerifyWebhookRequest request = VerifyWebhookRequest.builder()
                    .hubMode("subscribe")
                    .hubVerifyToken(VERIFY_TOKEN)
                    .hubChallenge(CHALLENGE)
                    .build();

                // when
                String result = whatsappWebhookService.verifyWebhook(request);

                // then
                assertThat(result).isEqualTo(CHALLENGE);
            }
        }

        @Nested
        class ShouldThrowForbidden {

            @ParameterizedTest
            @MethodSource(
                "com.kernotec.chatbootwp.service.WhatsappWebhookServiceImplTests#invalidVerifyWebhookCases")
            void givenInvalidRequest_thenThrowsForbidden(String hubMode, String hubVerifyToken) {
                // given
                VerifyWebhookRequest request = VerifyWebhookRequest.builder()
                    .hubMode(hubMode)
                    .hubVerifyToken(hubVerifyToken)
                    .hubChallenge(CHALLENGE)
                    .build();

                // when & then
                assertThatThrownBy(
                    () -> whatsappWebhookService.verifyWebhook(request)).isInstanceOf(
                        ResponseStatusException.class)
                    .satisfies(ex -> {
                        ResponseStatusException rse = (ResponseStatusException) ex;
                        assertThat(rse.getStatusCode()).isEqualTo(HttpStatus.FORBIDDEN);
                    });
            }
        }
    }

    @Nested
    class HandleWebhookEvent {

        @Nested
        class ShouldNotPublish {

            @Test
            void givenEmptyEntryList_thenDoesNotPublish() {
                // given
                HandleIncomingWebhookRequest request = HandleIncomingWebhookRequest.builder()
                    .object(MetaObjectEnum.whatsapp_business_account)
                    .entry(List.of())
                    .build();

                // when
                whatsappWebhookService.handleWebhookEvent(request);

                // then
                then(queueTaskPublisher).should(never())
                    .publish(any());
            }

            @Test
            void givenNullMessagesList_thenDoesNotPublish() {
                // given
                WpValueRequest value = WpValueRequest.builder()
                    .messagingProduct(MetaMessagingProductEnum.whatsapp)
                    .messages(null)
                    .build();
                WpChangeRequest change = WpChangeRequest.builder()
                    .value(value)
                    .field(MetaChangeFieldEnum.messages)
                    .build();
                WpEntryRequest entry = WpEntryRequest.builder()
                    .id("entry-1")
                    .changes(List.of(change))
                    .build();
                HandleIncomingWebhookRequest request = HandleIncomingWebhookRequest.builder()
                    .object(MetaObjectEnum.whatsapp_business_account)
                    .entry(List.of(entry))
                    .build();

                // when
                whatsappWebhookService.handleWebhookEvent(request);

                // then
                then(queueTaskPublisher).should(never())
                    .publish(any());
            }

            @ParameterizedTest
            @MethodSource(
                "com.kernotec.chatbootwp.service.WhatsappWebhookServiceImplTests#messageTypesWithNullText")
            void givenMessageTypesWithNullText_thenDoesNotPublish(MetaMessageTypeEnum messageType) {
                // given
                WpMessageRequest message = WpMessageRequest.builder()
                    .from("5511999999999")
                    .fromUserId("user-1")
                    .id("wamid-1")
                    .timestamp("1234567890")
                    .type(messageType)
                    .text(null)
                    .build();
                WpValueRequest value = WpValueRequest.builder()
                    .messagingProduct(MetaMessagingProductEnum.whatsapp)
                    .messages(List.of(message))
                    .build();
                WpChangeRequest change = WpChangeRequest.builder()
                    .value(value)
                    .field(MetaChangeFieldEnum.messages)
                    .build();
                WpEntryRequest entry = WpEntryRequest.builder()
                    .id("entry-1")
                    .changes(List.of(change))
                    .build();
                HandleIncomingWebhookRequest request = HandleIncomingWebhookRequest.builder()
                    .object(MetaObjectEnum.whatsapp_business_account)
                    .entry(List.of(entry))
                    .build();

                // when
                whatsappWebhookService.handleWebhookEvent(request);

                // then
                then(queueTaskPublisher).should(never())
                    .publish(any());
            }
        }

        @Nested
        class ShouldPublish {

            @Test
            void givenSingleMessageWithText_thenPublishesCorrectDto() {
                // given
                WpMessageRequest message = WpMessageRequest.builder()
                    .from("5511999999999")
                    .fromUserId("user-1")
                    .id("wamid-1")
                    .timestamp("1234567890")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("Hello World")
                        .build())
                    .build();
                WpValueRequest value = WpValueRequest.builder()
                    .messagingProduct(MetaMessagingProductEnum.whatsapp)
                    .messages(List.of(message))
                    .build();
                WpChangeRequest change = WpChangeRequest.builder()
                    .value(value)
                    .field(MetaChangeFieldEnum.messages)
                    .build();
                WpEntryRequest entry = WpEntryRequest.builder()
                    .id("entry-1")
                    .changes(List.of(change))
                    .build();
                HandleIncomingWebhookRequest request = HandleIncomingWebhookRequest.builder()
                    .object(MetaObjectEnum.whatsapp_business_account)
                    .entry(List.of(entry))
                    .build();

                // when
                whatsappWebhookService.handleWebhookEvent(request);

                // then
                ArgumentCaptor<TaskQueueDto> captor = ArgumentCaptor.forClass(TaskQueueDto.class);
                then(queueTaskPublisher).should(times(1))
                    .publish(captor.capture());
                TaskQueueDto published = captor.getValue();
                assertThat(published.from()).isEqualTo("5511999999999");
                assertThat(published.fromUserId()).isEqualTo("user-1");
                assertThat(published.wamId()).isEqualTo("wamid-1");
                assertThat(published.timestamp()).isEqualTo("1234567890");
                assertThat(published.type()).isEqualTo(MetaMessageTypeEnum.text);
                assertThat(published.body()).isEqualTo("Hello World");
            }

            @Test
            void givenMultipleMessages_thenPublishesEach() {
                // given
                WpMessageRequest message1 = WpMessageRequest.builder()
                    .from("5511999999999")
                    .fromUserId("user-1")
                    .id("wamid-1")
                    .timestamp("1234567890")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("First message")
                        .build())
                    .build();
                WpMessageRequest message2 = WpMessageRequest.builder()
                    .from("5511888888888")
                    .fromUserId("user-2")
                    .id("wamid-2")
                    .timestamp("1234567891")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("Second message")
                        .build())
                    .build();
                WpMessageRequest message3 = WpMessageRequest.builder()
                    .from("5511777777777")
                    .fromUserId("user-3")
                    .id("wamid-3")
                    .timestamp("1234567892")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("Third message")
                        .build())
                    .build();
                WpValueRequest value = WpValueRequest.builder()
                    .messagingProduct(MetaMessagingProductEnum.whatsapp)
                    .messages(List.of(message1, message2, message3))
                    .build();
                WpChangeRequest change = WpChangeRequest.builder()
                    .value(value)
                    .field(MetaChangeFieldEnum.messages)
                    .build();
                WpEntryRequest entry = WpEntryRequest.builder()
                    .id("entry-1")
                    .changes(List.of(change))
                    .build();
                HandleIncomingWebhookRequest request = HandleIncomingWebhookRequest.builder()
                    .object(MetaObjectEnum.whatsapp_business_account)
                    .entry(List.of(entry))
                    .build();

                // when
                whatsappWebhookService.handleWebhookEvent(request);

                // then
                then(queueTaskPublisher).should(times(3))
                    .publish(any());
            }

            @Test
            void givenMultipleChanges_thenProcessesAllChanges() {
                // given
                WpMessageRequest message1 = WpMessageRequest.builder()
                    .from("5511999999999")
                    .fromUserId("user-1")
                    .id("wamid-1")
                    .timestamp("1234567890")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("Message from change 1")
                        .build())
                    .build();
                WpMessageRequest message2 = WpMessageRequest.builder()
                    .from("5511888888888")
                    .fromUserId("user-2")
                    .id("wamid-2")
                    .timestamp("1234567891")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("Message from change 2")
                        .build())
                    .build();
                WpValueRequest value1 = WpValueRequest.builder()
                    .messagingProduct(MetaMessagingProductEnum.whatsapp)
                    .messages(List.of(message1))
                    .build();
                WpValueRequest value2 = WpValueRequest.builder()
                    .messagingProduct(MetaMessagingProductEnum.whatsapp)
                    .messages(List.of(message2))
                    .build();
                WpChangeRequest change1 = WpChangeRequest.builder()
                    .value(value1)
                    .field(MetaChangeFieldEnum.messages)
                    .build();
                WpChangeRequest change2 = WpChangeRequest.builder()
                    .value(value2)
                    .field(MetaChangeFieldEnum.messages)
                    .build();
                WpEntryRequest entry = WpEntryRequest.builder()
                    .id("entry-1")
                    .changes(List.of(change1, change2))
                    .build();
                HandleIncomingWebhookRequest request = HandleIncomingWebhookRequest.builder()
                    .object(MetaObjectEnum.whatsapp_business_account)
                    .entry(List.of(entry))
                    .build();

                // when
                whatsappWebhookService.handleWebhookEvent(request);

                // then
                then(queueTaskPublisher).should(times(2))
                    .publish(any());
            }

            @Test
            void givenMixedMessages_someWithTextSomeWithout_thenPublishesOnlyWithText() {
                // given
                WpMessageRequest textMessage = WpMessageRequest.builder()
                    .from("5511999999999")
                    .fromUserId("user-1")
                    .id("wamid-1")
                    .timestamp("1234567890")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("Valid message")
                        .build())
                    .build();
                WpMessageRequest imageMessage = WpMessageRequest.builder()
                    .from("5511888888888")
                    .fromUserId("user-2")
                    .id("wamid-2")
                    .timestamp("1234567891")
                    .type(MetaMessageTypeEnum.image)
                    .text(null)
                    .build();
                WpMessageRequest videoMessage = WpMessageRequest.builder()
                    .from("5511777777777")
                    .fromUserId("user-3")
                    .id("wamid-3")
                    .timestamp("1234567892")
                    .type(MetaMessageTypeEnum.video)
                    .text(null)
                    .build();
                WpMessageRequest anotherTextMessage = WpMessageRequest.builder()
                    .from("5511666666666")
                    .fromUserId("user-4")
                    .id("wamid-4")
                    .timestamp("1234567893")
                    .type(MetaMessageTypeEnum.text)
                    .text(WpTextRequest.builder()
                        .body("Another valid message")
                        .build())
                    .build();
                WpValueRequest value = WpValueRequest.builder()
                    .messagingProduct(MetaMessagingProductEnum.whatsapp)
                    .messages(List.of(textMessage, imageMessage, videoMessage, anotherTextMessage))
                    .build();
                WpChangeRequest change = WpChangeRequest.builder()
                    .value(value)
                    .field(MetaChangeFieldEnum.messages)
                    .build();
                WpEntryRequest entry = WpEntryRequest.builder()
                    .id("entry-1")
                    .changes(List.of(change))
                    .build();
                HandleIncomingWebhookRequest request = HandleIncomingWebhookRequest.builder()
                    .object(MetaObjectEnum.whatsapp_business_account)
                    .entry(List.of(entry))
                    .build();

                // when
                whatsappWebhookService.handleWebhookEvent(request);

                // then
                ArgumentCaptor<TaskQueueDto> captor = ArgumentCaptor.forClass(TaskQueueDto.class);
                then(queueTaskPublisher).should(times(2))
                    .publish(captor.capture());
                assertThat(captor.getAllValues()).extracting(TaskQueueDto::body)
                    .containsExactly("Valid message", "Another valid message");
            }
        }
    }
}
