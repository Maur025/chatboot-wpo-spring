package com.kernotec.chatbootwp.service;

import com.kernotec.chatbootwp.common.enums.MessageTypeEnum;
import com.kernotec.chatbootwp.common.enums.MetaMessageStatusEnum;
import com.kernotec.chatbootwp.queue.dto.TaskQueueDto;

public interface ChatMessageService {

    void persistMessage(TaskQueueDto task, MessageTypeEnum messageType,
        MetaMessageStatusEnum status);
}
