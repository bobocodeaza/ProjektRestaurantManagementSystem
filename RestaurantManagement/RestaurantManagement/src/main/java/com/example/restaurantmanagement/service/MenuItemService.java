package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.MenuItem;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MenuItemService {

    private final IRepository<MenuItem, Long> repository;

    public MenuItemService(IRepository<MenuItem, Long> repository) {
        this.repository = repository;
    }

    public List<MenuItem> getAll() {
        return repository.findAll();
    }

    public MenuItem getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Preparatul cu ID " + id + " nu exista."));
    }

    public MenuItem save(MenuItem item) {
        return repository.save(item);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Preparatul cu ID " + id + " nu exista.");
        }
        repository.deleteById(id);
    }
}