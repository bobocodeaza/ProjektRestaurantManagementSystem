package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.BusinessValidationException;
import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.MenuItem;
import com.example.restaurantmanagement.model.OrderLine;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderLineService {

    private final IRepository<OrderLine, Long> repository;
    private final MenuItemService menuItemService;

    public OrderLineService(IRepository<OrderLine, Long> repository, MenuItemService menuItemService) {
        this.repository = repository;
        this.menuItemService = menuItemService;
    }

    public List<OrderLine> getAll() {
        return repository.findAll();
    }

    public OrderLine getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Linia de comanda cu ID " + id + " nu exista."));
    }

    public OrderLine saveOrderLine(Long id, Long menuItemId, int quantity) {
        if (quantity < 1) {
            throw new BusinessValidationException("Cantitatea trebuie sa fie cel putin 1.");
        }
        MenuItem menuItem = menuItemService.getById(menuItemId);
        OrderLine line = (id != null) ? getById(id) : new OrderLine();
        line.setMenuItem(menuItem);
        line.setQuantity(quantity);
        return repository.save(line);
    }

    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException("Linia de comanda cu ID " + id + " nu exista.");
        }
        repository.deleteById(id);
    }
}