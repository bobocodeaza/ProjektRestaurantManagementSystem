package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Order;
import com.example.restaurantmanagement.model.OrderStatus;
import com.example.restaurantmanagement.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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
    public String list(Model model) {
        populateModel(model, new Order());
        return "orders";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        populateModel(model, orderService.getById(id));
        return "orders";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam Long customerId,
                       @RequestParam Long tableId,
                       @RequestParam(required = false) List<Long> itemIds,
                       @RequestParam OrderStatus status) {
        orderService.saveOrder(id, customerId, tableId, itemIds, status);
        return "redirect:/orders";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        orderService.delete(id);
        return "redirect:/orders";
    }

    private void populateModel(Model model, Order orderForm) {
        model.addAttribute("orders", orderService.getAll());
        model.addAttribute("orderForm", orderForm);
        model.addAttribute("customers", customerService.getAll());
        model.addAttribute("tables", tableService.getAll());
        model.addAttribute("menuItems", menuItemService.getAll());
        model.addAttribute("statuses", OrderStatus.values());
    }
}