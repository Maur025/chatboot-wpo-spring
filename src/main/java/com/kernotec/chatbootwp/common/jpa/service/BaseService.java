package com.kernotec.chatbootwp.common.jpa.service;

import com.kernotec.chatbootwp.common.jpa.entity.Identifiable;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.validation.annotation.Validated;

@Validated
public interface BaseService<T extends Identifiable<K>, K extends Serializable> {

    T save(T entity);

    List<T> saveAll(List<T> entities);

    boolean existsById(@NotNull K id);

    Optional<T> findById(@NotNull K id);

    T findByIdThrow(K id);

    List<T> findAll();

    List<T> findAllById(Iterable<K> ids);

    Page<T> findAll(Pageable pageable);

    long count();

    void deleteById(@NotNull K id);

    void delete(@NotNull T entity);

    void deleteAllById(List<K> ids);

    void deleteAll(List<T> entities);
}
