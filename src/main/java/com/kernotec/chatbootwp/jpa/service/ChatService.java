package com.kernotec.chatbootwp.jpa.service;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.common.jpa.service.BaseServiceImpl;
import com.kernotec.chatbootwp.jpa.entity.Chat;
import com.kernotec.chatbootwp.jpa.repository.ChatRepository;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ChatService extends BaseServiceImpl<Chat, UUID> {

    private final ChatRepository repository;

    @Override
    protected String resourceName() {
        return "Chat";
    }

    @Override
    protected BaseRepository<Chat, UUID> repository() {
        return repository;
    }

    public Optional<Chat> findByFromIdentifier(String fromIdentifier) {
        return repository.findByFromIdentifier(fromIdentifier);
    }
}
