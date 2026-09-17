package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.web.client.WhatsappClientService;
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

    @Override
    public void processTask(TaskQueueDto task) {
        if (task.body() == null || task.body()
            .isEmpty())
        {
            log.warn("Task body is empty, skipping processing for task {}", task);
            return;
        }

        chatMessageService.persistMessage(task);

        whatsappClientService.markMessageAsReadAndTyping(task.wamId());

        String response = chatbotService.chat(task.body(), "test");

        log.info("Response from chatbot service: {}", response);

        whatsappClientService.sendTextMessage(task.from(), response);
    }
}
