package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.BusinessValidationException;
import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.Order;
import com.example.restaurantmanagement.model.OrderStatus;
import com.example.restaurantmanagement.model.Table;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class TableService {

    private final IRepository<Table, Long> tableRepository;
    private final IRepository<Order, Long> orderRepository;

    public TableService(IRepository<Table, Long> tableRepository,
                        IRepository<Order, Long> orderRepository) {
        this.tableRepository = tableRepository;
        this.orderRepository = orderRepository;
    }

    public List<Table> getAll() {
        return tableRepository.findAll();
    }

    public Table getById(Long id) {
        return tableRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Masa cu ID " + id + " nu a fost gasita."));
    }

    public Table save(Table table) {
        boolean duplicateNumber = tableRepository.findAll().stream()
                .anyMatch(t -> t.getNumber() == table.getNumber()
                        && !Objects.equals(t.getId(), table.getId()));

        if (duplicateNumber) {
            throw new BusinessValidationException(
                    "Numar de masa duplicat",
                    "Exista deja o masa cu numarul " + table.getNumber() + "."
            );
        }

        return tableRepository.save(table);
    }

    public void delete(Long id) {
        Table table = getById(id);

        boolean hasOpenOrder = orderRepository.findAll().stream()
                .anyMatch(o -> o.getTable() != null
                        && o.getTable().getId().equals(id)
                        && o.getStatus() == OrderStatus.OPEN);

        if (hasOpenOrder || table.isOccupiedStatus()) {
            throw new BusinessValidationException(
                    "Masa este ocupata / are comanda deschisa",
                    "Masa #" + table.getNumber() + " este ocupata sau are o comanda deschisa si nu poate fi stearsa!"
            );
        }

        tableRepository.deleteById(id);
    }
}