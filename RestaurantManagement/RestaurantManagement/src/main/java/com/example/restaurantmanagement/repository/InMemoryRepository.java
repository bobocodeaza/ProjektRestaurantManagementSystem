package com.example.restaurantmanagement.repository;

import com.example.restaurantmanagement.model.Identifiable;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRepository<T extends Identifiable<Long>> implements IRepository<T, Long> {

    private final Map<Long, T> storage = new ConcurrentHashMap<>();

    @Override
    public synchronized T save(T entity) {
        if (entity.getId() == null) {
            long nextId = storage.keySet().stream().mapToLong(Long::longValue).max().orElse(0L) + 1L;
            entity.setId(nextId);
        }
        storage.put(entity.getId(), entity);
        return entity;
    }

    @Override
    public Optional<T> findById(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public List<T> findAll() {
        return storage.values().stream()
                .sorted(Comparator.comparing(Identifiable::getId))
                .toList();
    }

    @Override
    public void deleteById(Long id) {
        storage.remove(id);
    }

    @Override
    public boolean existsById(Long id) {
        return storage.containsKey(id);
    }

    @Override
    public long count() {
        return storage.size();
    }
}