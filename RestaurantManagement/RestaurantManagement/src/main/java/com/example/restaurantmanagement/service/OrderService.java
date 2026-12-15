package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.BusinessValidationException;
import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.Bill;
import com.example.restaurantmanagement.model.Customer;
import com.example.restaurantmanagement.model.MenuItem;
import com.example.restaurantmanagement.model.Order;
import com.example.restaurantmanagement.model.OrderStatus;
import com.example.restaurantmanagement.model.Table;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final IRepository<Order, Long> orderRepository;
    private final IRepository<Customer, Long> customerRepository;
    private final IRepository<Table, Long> tableRepository;
    private final IRepository<MenuItem, Long> menuItemRepository;
    private final IRepository<Bill, Long> billRepository;

    public OrderService(IRepository<Order, Long> orderRepository,
                        IRepository<Customer, Long> customerRepository,
                        IRepository<Table, Long> tableRepository,
                        IRepository<MenuItem, Long> menuItemRepository,
                        IRepository<Bill, Long> billRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.tableRepository = tableRepository;
        this.menuItemRepository = menuItemRepository;
        this.billRepository = billRepository;
    }

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comanda cu ID " + id + " nu a fost gasita."));
    }

    public Order save(Long id, Long customerId, Long tableId, List<Long> itemIds, OrderStatus status) {
        if (itemIds == null || itemIds.isEmpty()) {
            throw new BusinessValidationException(
                    "Comanda fara preparate",
                    "Comanda trebuie sa contina cel putin un preparat."
            );
        }

        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new ResourceNotFoundException("Clientul cu ID " + customerId + " nu a fost gasit."));

        Table table = tableRepository.findById(tableId)
                .orElseThrow(() -> new ResourceNotFoundException("Masa cu ID " + tableId + " nu a fost gasita."));

        List<MenuItem> selectedItems = new ArrayList<>();
        double totalAmount = 0.0;
        for (Long itemId : itemIds) {
            MenuItem menuItem = menuItemRepository.findById(itemId)
                    .orElseThrow(() -> new ResourceNotFoundException("Preparatul cu ID " + itemId + " nu a fost gasit."));
            selectedItems.add(menuItem);
            totalAmount += menuItem.getPrice();
        }

        Order order;
        Long previousTableId = null;
        if (id != null) {
            order = getById(id);
            if (order.getTable() != null) {
                previousTableId = order.getTable().getId();
            }
        } else {
            order = new Order();
            order.setOrderTime(LocalDateTime.now());
        }

        OrderStatus finalStatus = (status != null) ? status : OrderStatus.OPEN;

        order.setCustomer(customer);
        order.setTable(table);
        order.setItems(selectedItems);
        order.setTotalAmount(totalAmount);
        order.setStatus(finalStatus);

        Order savedOrder = orderRepository.save(order);

        updateTableOccupancy(table.getId());
        if (previousTableId != null && !previousTableId.equals(table.getId())) {
            updateTableOccupancy(previousTableId);
        }

        return savedOrder;
    }

    public void delete(Long id) {
        Order order = getById(id);

        if (order.getStatus() == OrderStatus.OPEN) {
            throw new BusinessValidationException(
                    "Comanda este inca DESCHISA (OPEN)",
                    "Nu poti sterge Comanda #" + id + " cat timp este deschisa pe Masa #" +
                            order.getTable().getNumber() + ". Schimba statusul in CLOSED mai intai!"
            );
        }

        boolean hasBill = billRepository.findAll().stream()
                .anyMatch(b -> b.getOrder() != null && b.getOrder().getId().equals(id));
        if (hasBill) {
            throw new BusinessValidationException(
                    "Comanda are factura emisa",
                    "Nu poti sterge Comanda #" + id + " deoarece are deja o factura asociata."
            );
        }

        Long tableId = (order.getTable() != null) ? order.getTable().getId() : null;
        orderRepository.deleteById(id);

        if (tableId != null) {
            updateTableOccupancy(tableId);
        }
    }

    private void updateTableOccupancy(Long tableId) {
        tableRepository.findById(tableId).ifPresent(t -> {
            boolean hasOpenOrder = orderRepository.findAll().stream()
                    .anyMatch(o -> o.getTable() != null
                            && o.getTable().getId().equals(tableId)
                            && o.getStatus() == OrderStatus.OPEN);
            t.setOccupiedStatus(hasOpenOrder);
            tableRepository.save(t);
        });
    }
}