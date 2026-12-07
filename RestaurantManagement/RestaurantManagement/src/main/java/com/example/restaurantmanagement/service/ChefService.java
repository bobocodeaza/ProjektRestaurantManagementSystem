package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.Chef;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefService {

    private final IRepository<Chef, Long> repository;

    public ChefService(IRepository<Chef, Long> repository) {
        this.repository = repository;
    }

    public List<Chef> getAll() {
        return repository.findAll();
    }

    public Chef getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Bucatarul cu ID " + id + " nu exista."));
    }

    public Chef save(Chef chef) {
        return repository.save(chef);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Bucatarul cu ID " + id + " nu exista.");
        }
        repository.deleteById(id);
    }
}