package com.zilla.wallet_ledger.core.commons.services.interfaces;

import com.zilla.wallet_ledger.core.commons.models.Audit;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface BaseService<T extends Audit> {

    T getById(String id);

    List<T> getAllByIdIn(List<String> ids);

    Optional<T> getOne(String id);

    Optional<T> getOneWithPessimisticWrite(String id);

    Optional<T> getOneWithPessimisticRead(String id);

    Page<T> getAll(Pageable pageable);

    List<T> getAll();

    Page<T> getAllByCreatedAtBetween(Instant from, Instant to, Pageable pageable);

    boolean existsById(String id);

    long count();
}
