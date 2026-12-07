package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.BusinessValidationException;
import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.Table;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TableService {

    private final IRepository<Table, Long> repository;

    public TableService(IRepository<Table, Long> repository) {
        this.repository = repository;
    }

    public List<Table> getAll() {
        return repository.findAll();
    }

    public Table getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Masa cu ID " + id + " nu exista."));
    }

    public Table save(Table table) {
        boolean duplicateNumber = repository.findAll().stream()
                .anyMatch(t -> t.getNumber() == table.getNumber() && !t.getId().equals(table.getId()));
        if (duplicateNumber) {
            throw new BusinessValidationException("Exista deja o masa cu numarul " + table.getNumber() + ".");
        }
        return repository.save(table);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Masa cu ID " + id + " nu exista.");
        }
        repository.deleteById(id);
    }
}