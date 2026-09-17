package com.kernotec.chatbootwp.common.jpa.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Version;
import java.time.ZonedDateTime;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;
import org.hibernate.annotations.OptimisticLock;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

@Getter
@Setter
@FieldDefaults(level = AccessLevel.PRIVATE)
@MappedSuperclass
@EntityListeners({AuditingEntityListener.class})
public abstract class BaseAuditEntity extends BaseEntity {

    @OptimisticLock(excluded = true)
    @CreatedDate
    @Column(name = "created_at", nullable = false, columnDefinition = "timestamp default now()")
    private ZonedDateTime createdAt;

    @OptimisticLock(excluded = true)
    @CreatedBy
    @Column(name = "created_by")
    private String createdBy;

    @OptimisticLock(excluded = true)
    @LastModifiedDate
    @Column(name = "updated_at", nullable = false, columnDefinition = "timestamp default now()")
    private ZonedDateTime updatedAt;

    @OptimisticLock(excluded = true)
    @LastModifiedBy
    @Column(name = "updated_by")
    private String updatedBy;

    @Version
    @Column(name = "version", nullable = false, columnDefinition = "bigint default 0")
    private Long version = 0L;
}
