package com.kernotec.chatbootwp.queue;

import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import com.kernotec.chatbootwp.service.ProcessQueueTaskService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class QueueTaskConsumer {

    private final ProcessQueueTaskService processQueueTaskService;

    @RabbitListener(queues = "${rabbit-mq-queue-config.main-queue}")
    public void processTask(TaskQueueDto task) {
        log.debug("Procesing task {}", task);

        processQueueTaskService.processTask(task);
    }

    @RabbitListener(queues = "${rabbit-mq-queue-config.dlq-queue}")
    public void processFailedTask(TaskQueueDto task) {
        log.info("Procesing failed task {}", task);
    }
}
