package com.zilla.wallet_ledger.core.commons.repositories;

import com.zilla.wallet_ledger.core.commons.models.Audit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import org.springframework.data.repository.query.Param;

import javax.persistence.LockModeType;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Shared JPA repository contract with pessimistic locking helpers modeled on bnpl-service.
 */
@NoRepositoryBean
public interface BaseRepository<T extends Audit> extends JpaRepository<T, String> {

    Page<T> getAllByCreatedAtBetween(Instant from, Instant to, Pageable pageable);

    List<T> getAllByIdIn(List<String> ids);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT e FROM #{#entityName} e WHERE e.id = :id")
    Optional<T> findOneById_(@Param("id") String id);

    @Lock(LockModeType.PESSIMISTIC_READ)
    @Query("SELECT e FROM #{#entityName} e WHERE e.id = :id")
    Optional<T> findOneById__(@Param("id") String id);
}
