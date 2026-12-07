package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.Server;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ServerService {

    private final IRepository<Server, Long> repository;

    public ServerService(IRepository<Server, Long> repository) {
        this.repository = repository;
    }

    public List<Server> getAll() {
        return repository.findAll();
    }

    public Server getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ospatarul cu ID " + id + " nu exista."));
    }

    public Server save(Server server) {
        return repository.save(server);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Ospatarul cu ID " + id + " nu exista.");
        }
        repository.deleteById(id);
    }
}