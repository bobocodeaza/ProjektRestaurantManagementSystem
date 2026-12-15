package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Order;
import com.example.restaurantmanagement.model.OrderStatus;
import com.example.restaurantmanagement.service.CustomerService;
import com.example.restaurantmanagement.service.MenuItemService;
import com.example.restaurantmanagement.service.OrderService;
import com.example.restaurantmanagement.service.TableService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/orders")
public class OrderWebController {

    private final OrderService orderService;
    private final CustomerService customerService;
    private final TableService tableService;
    private final MenuItemService menuItemService;

    public OrderWebController(OrderService orderService,
                              CustomerService customerService,
                              TableService tableService,
                              MenuItemService menuItemService) {
        this.orderService = orderService;
        this.customerService = customerService;
        this.tableService = tableService;
        this.menuItemService = menuItemService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String status,
                       @RequestParam(required = false) Long customerId,
                       @RequestParam(required = false) Long tableId,
                       @RequestParam(required = false) String sortBy,
                       Model model) {
        List<Order> orders = orderService.getAll();

        if (status != null && !status.isBlank()) {
            orders = orders.stream()
                    .filter(o -> o.getStatus() != null && o.getStatus().name().equals(status))
                    .toList();
        }
        if (customerId != null) {
            orders = orders.stream()
                    .filter(o -> o.getCustomer() != null && o.getCustomer().getId().equals(customerId))
                    .toList();
        }
        if (tableId != null) {
            orders = orders.stream()
                    .filter(o -> o.getTable() != null && o.getTable().getId().equals(tableId))
                    .toList();
        }

        if ("total_desc".equals(sortBy)) {
            orders = orders.stream()
                    .sorted(Comparator.comparingDouble(Order::getTotalAmount).reversed())
                    .toList();
        } else if ("total_asc".equals(sortBy)) {
            orders = orders.stream()
                    .sorted(Comparator.comparingDouble(Order::getTotalAmount))
                    .toList();
        } else if ("id_desc".equals(sortBy)) {
            orders = orders.stream()
                    .sorted(Comparator.comparing(Order::getId, Comparator.nullsLast(Comparator.naturalOrder())).reversed())
                    .toList();
        } else if ("status".equals(sortBy)) {
            orders = orders.stream()
                    .sorted(Comparator.comparing(o -> o.getStatus() != null ? o.getStatus().name() : ""))
                    .toList();
        }

        model.addAttribute("orders", orders);
        model.addAttribute("customers", customerService.getAll());
        model.addAttribute("tables", tableService.getAll());
        model.addAttribute("menuItems", menuItemService.getAll());
        model.addAttribute("statuses", OrderStatus.values());
        model.addAttribute("orderForm", new Order());
        model.addAttribute("selectedStatus", status);
        model.addAttribute("selectedCustomerId", customerId);
        model.addAttribute("selectedTableId", tableId);
        model.addAttribute("sortBy", sortBy);
        return "orders";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam Long customerId,
                       @RequestParam Long tableId,
                       @RequestParam(required = false) List<Long> itemIds,
                       @RequestParam OrderStatus status) {
        orderService.save(id, customerId, tableId, itemIds, status);
        return "redirect:/orders";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("orderForm", orderService.getById(id));
        model.addAttribute("orders", orderService.getAll());
        model.addAttribute("customers", customerService.getAll());
        model.addAttribute("tables", tableService.getAll());
        model.addAttribute("menuItems", menuItemService.getAll());
        model.addAttribute("statuses", OrderStatus.values());
        return "orders";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        orderService.delete(id);
        return "redirect:/orders";
    }
}