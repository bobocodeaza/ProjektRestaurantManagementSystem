package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.OrderLine;
import com.example.restaurantmanagement.service.MenuItemService;
import com.example.restaurantmanagement.service.OrderLineService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/order-lines")
public class OrderLineWebController {

    private final OrderLineService orderLineService;
    private final MenuItemService menuItemService;

    public OrderLineWebController(OrderLineService orderLineService, MenuItemService menuItemService) {
        this.orderLineService = orderLineService;
        this.menuItemService = menuItemService;
    }

    @GetMapping
    public String list(Model model) {
        populateModel(model, new OrderLine());
        return "order-lines";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        populateModel(model, orderLineService.getById(id));
        return "order-lines";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam Long menuItemId,
                       @RequestParam int quantity) {
        orderLineService.saveOrderLine(id, menuItemId, quantity);
        return "redirect:/order-lines";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        orderLineService.delete(id);
        return "redirect:/order-lines";
    }

    private void populateModel(Model model, OrderLine form) {
        model.addAttribute("orderLines", orderLineService.getAll());
        model.addAttribute("orderLineForm", form);
        model.addAttribute("menuItems", menuItemService.getAll());
    }
}