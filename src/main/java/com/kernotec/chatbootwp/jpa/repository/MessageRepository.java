package com.kernotec.chatbootwp.jpa.repository;

import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import com.kernotec.chatbootwp.jpa.entity.Message;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MessageRepository extends BaseRepository<Message, UUID> {

    Optional<Message> findByWamId(String wamId);

    @Query("""
        SELECT m FROM Message m
        WHERE m.chat.fromIdentifier = :fromIdentifier
        AND m.timestamp >= :startTime
        ORDER BY m.timestamp ASC
        """)
    List<Message> findByFromIdentifierAndTimestamp(@Param("fromIdentifier") String fromIdentifier,
        @Param("startTime") Long startTime);
}
