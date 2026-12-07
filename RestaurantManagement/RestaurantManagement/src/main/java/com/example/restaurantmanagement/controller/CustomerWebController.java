package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Customer;
import com.example.restaurantmanagement.service.CustomerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/customers")
public class CustomerWebController {

    private final CustomerService service;

    public CustomerWebController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("customers", service.getAll());
        model.addAttribute("customerForm", new Customer());
        return "customers";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("customers", service.getAll());
        model.addAttribute("customerForm", service.getById(id));
        return "customers";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("customerForm") Customer customer,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("customers", service.getAll());
            return "customers";
        }
        service.save(customer);
        return "redirect:/customers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/customers";
    }
}