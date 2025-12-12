package edu.bbte.bibliospring.model;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Setter;
import lombok.ToString;

import java.util.Objects;
import java.util.UUID;

@MappedSuperclass
@EqualsAndHashCode
@Setter
@ToString
public abstract class AbstractModel {
    @Column(name = "uuid", nullable = false, length = 36, unique = true)
    private String uuid;

    public String getUuid() {
        ensureUuid();
        return uuid;
    }

    private void ensureUuid() {
        if (uuid == null) {
            uuid = UUID.randomUUID().toString();
        }
    }

    @PrePersist
    public void prePersist() {
        ensureUuid();
    }
}
