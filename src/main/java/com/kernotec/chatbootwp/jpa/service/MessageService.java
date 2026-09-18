package com.kernotec.chatbootwp.jpa.service;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.common.jpa.service.BaseServiceImpl;
import com.kernotec.chatbootwp.jpa.entity.Message;
import com.kernotec.chatbootwp.jpa.repository.MessageRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageService extends BaseServiceImpl<Message, UUID> {

    private final MessageRepository repository;

    @Override
    protected String resourceName() {
        return "Message";
    }

    @Override
    protected BaseRepository<Message, UUID> repository() {
        return repository;
    }

    public Optional<Message> findByWamId(String wamId) {
        return repository.findByWamId(wamId);
    }

    public List<Message> findByFromIdentifierAndTimestamp(String fromIdentifier, Long startTime)
    {
        return repository.findByFromIdentifierAndTimestamp(fromIdentifier, startTime);
    }
}
