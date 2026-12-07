package com.example.restaurantmanagement.repository;

import com.example.restaurantmanagement.model.Identifiable;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class InFileRepository<T extends Identifiable<Long>> implements IRepository<T, Long> {

    private final Path filePath;
    private final Class<T> entityClass;
    private final ObjectMapper objectMapper;

    public InFileRepository(String storageDir, String fileName, Class<T> entityClass) {
        this.filePath = Paths.get(storageDir, fileName);
        this.entityClass = entityClass;
        this.objectMapper = new ObjectMapper();
        this.objectMapper.registerModule(new JavaTimeModule());
        this.objectMapper.enable(SerializationFeature.INDENT_OUTPUT);
        this.objectMapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        initFile();
    }

    private void initFile() {
        try {
            if (filePath.getParent() != null) {
                Files.createDirectories(filePath.getParent());
            }
            if (!Files.exists(filePath)) {
                Files.writeString(filePath, "[]");
            }
        } catch (IOException e) {
            throw new RuntimeException("Eroare la initializarea fisierului JSON: " + filePath, e);
        }
    }

    private synchronized List<T> readAllFromFile() {
        try {
            if (!Files.exists(filePath) || Files.size(filePath) == 0) {
                return new ArrayList<>();
            }
            JavaType listType = objectMapper.getTypeFactory()
                    .constructCollectionType(List.class, entityClass);
            return objectMapper.readValue(filePath.toFile(), listType);
        } catch (IOException e) {
            throw new RuntimeException("Eroare la citirea din fisierul JSON: " + filePath, e);
        }
    }

    private synchronized void writeAllToFile(List<T> items) {
        try {
            items.sort(Comparator.comparing(Identifiable::getId));
            objectMapper.writeValue(filePath.toFile(), items);
        } catch (IOException e) {
            throw new RuntimeException("Eroare la scrierea in fisierul JSON: " + filePath, e);
        }
    }

    @Override
    public synchronized T save(T entity) {
        List<T> items = readAllFromFile();
        if (entity.getId() == null) {
            long nextId = items.stream()
                    .mapToLong(Identifiable::getId)
                    .max()
                    .orElse(0L) + 1L;
            entity.setId(nextId);
            items.add(entity);
        } else {
            items.removeIf(item -> Objects.equals(item.getId(), entity.getId()));
            items.add(entity);
        }
        writeAllToFile(items);
        return entity;
    }

    @Override
    public Optional<T> findById(Long id) {
        return readAllFromFile().stream()
                .filter(item -> Objects.equals(item.getId(), id))
                .findFirst();
    }

    @Override
    public List<T> findAll() {
        return readAllFromFile();
    }

    @Override
    public synchronized void deleteById(Long id) {
        List<T> items = readAllFromFile();
        items.removeIf(item -> Objects.equals(item.getId(), id));
        writeAllToFile(items);
    }

    @Override
    public boolean existsById(Long id) {
        return findById(id).isPresent();
    }

    @Override
    public long count() {
        return readAllFromFile().size();
    }
}