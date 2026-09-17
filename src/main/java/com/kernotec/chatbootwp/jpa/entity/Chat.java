package com.kernotec.chatbootwp.jpa.entity;

import com.kernotec.chatbootwp.common.jpa.entity.BaseAuditEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "chats", indexes = {@Index(name = "idx_chat_from", columnList = "from")})
public class Chat extends BaseAuditEntity {

    @Column(name = "from", nullable = false, unique = true)
    private String from;

    @Column(name = "from_user_id", nullable = false)
    private String fromUserId;
}
