package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.common.enums.MessageTypeEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessageStatusEnum;
import com.kernotec.chatbootwp.jpa.service.MessageService;
import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.web.client.WhatsappClientService;
import com.kernotec.chatbootwp.web.client.dto.request.WhatsappMessageRequest;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProcessQueueTaskServiceImpl implements ProcessQueueTaskService {

    private final WhatsappClientService whatsappClientService;
    private final ChatbotService chatbotService;
    private final ChatMessageService chatMessageService;
    private final MessageService messageService;

    @Override
    public void processTask(TaskQueueDto task) {
        if (task.body() == null || task.body()
            .isEmpty())
        {
            log.warn("Task body is empty, skipping processing for task {}", task);
            return;
        }

        if (messageService.findByWamId(task.wamId())
            .isPresent())
        {
            log.warn(
                "Message with wamId {} already exists, skipping processing for task {}",
                task.wamId(), task
            );
            return;
        }

        chatMessageService.persistMessage(
            task, MessageTypeEnum.INCOMING, MetaMessageStatusEnum.delivered);

        whatsappClientService.markMessageAsReadAndTyping(task.wamId());

        String response = chatbotService.chat(task.body(), task.from());

        log.info("Response from chatbot service: {}", response);

        WhatsappMessageRequest whatsappMessageSent = whatsappClientService.sendTextMessage(
            task.from(), response);

        chatMessageService.persistMessage(
            TaskQueueDto.builder()
                .from(whatsappMessageSent.to())
                .wamId(whatsappMessageSent.messageId())
                .body(whatsappMessageSent.text()
                    .body())
                .timestamp(String.valueOf(Instant.now()
                    .getEpochSecond()))
                .type(whatsappMessageSent.type())
                .build(), MessageTypeEnum.OUTGOING, MetaMessageStatusEnum.sent
        );
    }
}
