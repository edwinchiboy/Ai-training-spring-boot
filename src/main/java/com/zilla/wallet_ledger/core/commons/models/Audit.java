package com.zilla.wallet_ledger.core.commons.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.hibernate.Hibernate;

import javax.persistence.Column;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;
import javax.persistence.PrePersist;
import javax.persistence.PreUpdate;
import java.io.Serializable;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

/**
 * Shared JPA base class providing UUID string identifiers and UTC audit timestamps.
 */
@Getter
@Setter
@ToString
@MappedSuperclass
public abstract class Audit implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "id", nullable = false, updatable = false, length = 64)
    protected String id;

    @Column(name = "created_at", nullable = false, updatable = false)
    protected Instant createdAt;

    @JsonIgnore
    @Column(name = "updated_at")
    protected Instant updatedAt;

    protected Audit() {
    }

    protected Audit(final String id, final Instant createdAt, final Instant updatedAt) {
        this.id = id;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    @PrePersist
    public void init() {
        setUpdatedAt(null);
        if (this.createdAt == null) {
            setCreatedAt(Instant.now());
        }
        if (this.id == null || this.id.trim().isEmpty()) {
            this.id = UUID.randomUUID().toString();
        }
    }

    @PreUpdate
    public void beforeUpdate() {
        setUpdatedAt(Instant.now());
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || Hibernate.getClass(this) != Hibernate.getClass(o)) {
            return false;
        }
        final Audit audit = (Audit) o;
        return id != null && Objects.equals(id, audit.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
