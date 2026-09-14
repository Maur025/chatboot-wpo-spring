package com.kernotec.chatbootwp.queue;

import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class QueueTaskConsumer {

    @RabbitListener(queues = "${rabbit-mq-queue-config.main-queue}")
    public void processTask(TaskQueueDto task) {
        log.info("Procesing task ID {}", task);
        log.info("Data received name: {}, description: {}", task.name(), task.description());
    }

    @RabbitListener(queues = "${rabbit-mq-queue-config.dlq-queue}")
    public void processFailedTask(TaskQueueDto task) {
        log.info("Procesing failed task ID {}", task);
        log.info("Data received name: {}, description: {}", task.name(), task.description());
    }
}
