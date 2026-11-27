package com.zilla.wallet_ledger.core.commons.services;

import com.zilla.wallet_ledger.core.commons.exceptions.NotFoundException;
import com.zilla.wallet_ledger.core.commons.models.Audit;
import com.zilla.wallet_ledger.core.commons.repositories.BaseRepository;
import com.zilla.wallet_ledger.core.commons.services.interfaces.BaseService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public class BaseServiceImpl<T extends Audit, R extends BaseRepository<T>> implements BaseService<T> {

    protected final R repository;

    public BaseServiceImpl(final R repository) {
        this.repository = repository;
    }

    @Override
    public T getById(final String id) {
        return repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Resource does not exist: " + id));
    }

    @Override
    public List<T> getAllByIdIn(final List<String> ids) {
        return repository.getAllByIdIn(ids);
    }

    @Override
    public Optional<T> getOne(final String id) {
        return repository.findById(id);
    }

    @Override
    public Optional<T> getOneWithPessimisticWrite(final String id) {
        return repository.findOneById_(id);
    }

    @Override
    public Optional<T> getOneWithPessimisticRead(final String id) {
        return repository.findOneById__(id);
    }

    @Override
    public Page<T> getAll(final Pageable pageable) {
        return repository.findAll(pageable);
    }

    @Override
    public List<T> getAll() {
        return repository.findAll();
    }

    @Override
    public Page<T> getAllByCreatedAtBetween(final Instant from, final Instant to, final Pageable pageable) {
        return repository.getAllByCreatedAtBetween(from, to, pageable);
    }

    @Override
    public boolean existsById(final String id) {
        return repository.existsById(id);
    }

    @Override
    public long count() {
        return repository.count();
    }

    protected T save(final T model) {
        return repository.save(model);
    }

    protected List<T> save(final List<T> models) {
        return repository.saveAll(models);
    }

    protected T saveAndFlush(final T model) {
        return repository.saveAndFlush(model);
    }
}
