package com.coldchain.storage.platform.shared.infrastructure.persistence;

import tools.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.MappedSuperclass;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import java.time.LocalDateTime;

@MappedSuperclass
@EntityListeners(AuditingEntityListener.class)
public abstract class AuditableEntity {
    @CreatedDate @JsonIgnore @Column(name="created_at", nullable=false, updatable=false)
    private LocalDateTime createdAt;
    @LastModifiedDate @JsonIgnore @Column(name="updated_at", nullable=false)
    private LocalDateTime updatedAt;
    @JsonIgnore public LocalDateTime getCreatedAt() { return createdAt; }
    @JsonIgnore public LocalDateTime getUpdatedAt() { return updatedAt; }
}
