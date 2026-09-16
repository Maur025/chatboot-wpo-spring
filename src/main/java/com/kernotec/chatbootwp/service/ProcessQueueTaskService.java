package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;

public interface ProcessQueueTaskService {

    void processTask(TaskQueueDto task);
}
