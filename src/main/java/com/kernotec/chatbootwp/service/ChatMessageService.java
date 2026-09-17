package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;

public interface ChatMessageService {

    void persistMessage(TaskQueueDto task);
}
