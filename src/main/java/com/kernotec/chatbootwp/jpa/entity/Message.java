package com.kernotec.chatbootwp.jpa.entity;

import com.kernotec.chatbootwp.common.jpa.entity.BaseAuditEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "messages", indexes = {@Index(name = "idx_message_wam_id", columnList = "wam_id")})
public class Message extends BaseAuditEntity {

    @Column(name = "wam_id", nullable = false, unique = true)
    private String wamId;

    @Column(name = "timestamp", nullable = false)
    private Long timestamp;

    @Column(name = "body_type", nullable = false)
    private String bodyType;

    @Column(name = "body", nullable = false, columnDefinition = "TEXT")
    private String body;

    @Column(name = "status")
    private String status;

    @Column(name = "message_type", nullable = false)
    private String messageType;

    @Column(name = "is_bot_read", nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean isBotRead = false;

    @Column(name = "was_referred", nullable = false, columnDefinition = "BOOLEAN DEFAULT FALSE")
    private boolean wasReferred = false;

    @Column(name = "chat_id", nullable = false)
    private UUID chatId;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "chat_id", referencedColumnName = "id", insertable = false,
                updatable = false)
    private Chat chat;
}
