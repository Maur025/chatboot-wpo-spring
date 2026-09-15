package com.kernotec.chatbootwp.queue;

import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.service.ChatbotService;
import com.kernotec.chatbootwp.web.client.WhatsappClientService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
@RequiredArgsConstructor
public class QueueTaskConsumer {

    private final ChatbotService chatbotService;
    private final WhatsappClientService whatsappClientService;

    @RabbitListener(queues = "${rabbit-mq-queue-config.main-queue}")
    public void processTask(TaskQueueDto task) {
        log.info("Procesing task {}", task);

        String response = chatbotService.chat(task.body(), "test");

        whatsappClientService.sendTextMessage(task.from(), response);
    }

    @RabbitListener(queues = "${rabbit-mq-queue-config.dlq-queue}")
    public void processFailedTask(TaskQueueDto task) {
        log.info("Procesing failed task {}", task);
    }
}
