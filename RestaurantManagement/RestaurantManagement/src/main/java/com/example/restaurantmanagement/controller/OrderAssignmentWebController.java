package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.OrderAssignment;
import com.example.restaurantmanagement.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/order-assignments")
public class OrderAssignmentWebController {

    private final OrderAssignmentService assignmentService;
    private final OrderService orderService;
    private final ChefService chefService;
    private final ServerService serverService;

    public OrderAssignmentWebController(OrderAssignmentService assignmentService,
                                        OrderService orderService,
                                        ChefService chefService,
                                        ServerService serverService) {
        this.assignmentService = assignmentService;
        this.orderService = orderService;
        this.chefService = chefService;
        this.serverService = serverService;
    }

    @GetMapping
    public String list(Model model) {
        populateModel(model, new OrderAssignment());
        return "order-assignments";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        populateModel(model, assignmentService.getById(id));
        return "order-assignments";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam Long orderId,
                       @RequestParam Long chefId,
                       @RequestParam Long serverId,
                       @RequestParam(required = false) String notes) {
        assignmentService.saveAssignment(id, orderId, chefId, serverId, notes);
        return "redirect:/order-assignments";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        assignmentService.delete(id);
        return "redirect:/order-assignments";
    }

    private void populateModel(Model model, OrderAssignment form) {
        model.addAttribute("assignments", assignmentService.getAll());
        model.addAttribute("assignmentForm", form);
        model.addAttribute("orders", orderService.getAll());
        model.addAttribute("chefs", chefService.getAll());
        model.addAttribute("servers", serverService.getAll());
    }
}