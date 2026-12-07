package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.BusinessValidationException;
import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.*;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final IRepository<Order, Long> orderRepository;
    private final CustomerService customerService;
    private final TableService tableService;
    private final MenuItemService menuItemService;

    public OrderService(IRepository<Order, Long> orderRepository,
                        CustomerService customerService,
                        TableService tableService,
                        MenuItemService menuItemService) {
        this.orderRepository = orderRepository;
        this.customerService = customerService;
        this.tableService = tableService;
        this.menuItemService = menuItemService;
    }

    public List<Order> getAll() {
        return orderRepository.findAll();
    }

    public Order getById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Comanda cu ID " + id + " nu exista."));
    }

    public Order saveOrder(Long id, Long customerId, Long tableId, List<Long> itemIds, OrderStatus status) {
        if (itemIds == null || itemIds.isEmpty()) {
            throw new BusinessValidationException("Comanda trebuie sa contina cel putin un preparat.");
        }
        Customer customer = customerService.getById(customerId);
        Table table = tableService.getById(tableId);
        List<MenuItem> items = itemIds.stream().map(menuItemService::getById).toList();

        Order order = (id != null) ? getById(id) : new Order();
        order.setCustomer(customer);
        order.setTable(table);
        order.setItems(items);
        order.setStatus(status != null ? status : OrderStatus.OPEN);
        if (order.getOrderTime() == null) {
            order.setOrderTime(LocalDateTime.now());
        }
        order.recalculateTotal();
        return orderRepository.save(order);
    }

    public void delete(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new ResourceNotFoundException("Comanda cu ID " + id + " nu exista.");
        }
        orderRepository.deleteById(id);
    }
}