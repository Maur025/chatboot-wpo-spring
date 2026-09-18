package com.kernotec.chatbootwp.jpa.repository;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.jpa.entity.Message;
import java.util.Optional;
import java.util.UUID;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends BaseRepository<Message, UUID> {

    Optional<Message> findByWamId(String wamId);
}
