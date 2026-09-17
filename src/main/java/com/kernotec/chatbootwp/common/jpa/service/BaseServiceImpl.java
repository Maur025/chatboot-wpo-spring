package com.kernotec.chatbootwp.common.jpa.service;

import com.kernotec.chatbootwp.common.exception.ResourceNotFoundException;
import com.kernotec.chatbootwp.common.jpa.entity.Identifiable;
import com.kernotec.chatbootwp.common.jpa.repository.BaseRepository;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

@Transactional(readOnly = true)
public abstract class BaseServiceImpl<T extends Identifiable<K>, K extends Serializable> implements
    BaseService<T, K>
{

    protected abstract String resourceName();

    protected abstract BaseRepository<T, K> repository();

    @Override
    @Transactional
    public T save(T entity) {
        return repository().save(entity);
    }

    @Override
    @Transactional
    public List<T> saveAll(List<T> entities) {
        return repository().saveAll(entities);
    }

    @Override
    public boolean existsById(K id) {
        return repository().existsById(id);
    }

    @Override
    public Optional<T> findById(K id) {
        return repository().findById(id);
    }

    @Override
    public T findByIdThrow(K id) {
        return findById(id).orElseThrow(
            () -> new ResourceNotFoundException(String.format("%s[id=%s]", resourceName(), id)));
    }

    @Override
    public List<T> findAll() {
        return repository().findAll();
    }

    @Override
    public List<T> findAllById(Iterable<K> ids) {
        return repository().findAllById(ids);
    }

    @Override
    public Page<T> findAll(Pageable pageable) {
        return repository().findAll(pageable);
    }

    @Override
    public long count() {
        return repository().count();
    }

    @Override
    @Transactional
    public void deleteById(K id) {
        repository().deleteById(id);
    }

    @Override
    @Transactional
    public void delete(T entity) {
        repository().delete(entity);
    }

    @Override
    @Transactional
    public void deleteAllById(List<K> ids) {
        repository().deleteAllById(ids);
    }

    @Override
    @Transactional
    public void deleteAll(List<T> entities) {
        repository().deleteAll(entities);
    }
}
