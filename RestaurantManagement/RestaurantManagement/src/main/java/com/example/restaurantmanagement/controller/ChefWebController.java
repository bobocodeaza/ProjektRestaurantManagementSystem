package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Chef;
import com.example.restaurantmanagement.service.ChefService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/chefs")
public class ChefWebController {

    private final ChefService service;

    public ChefWebController(ChefService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("chefs", service.getAll());
        model.addAttribute("chefForm", new Chef());
        return "chefs";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("chefs", service.getAll());
        model.addAttribute("chefForm", service.getById(id));
        return "chefs";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("chefForm") Chef chef,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("chefs", service.getAll());
            return "chefs";
        }
        service.save(chef);
        return "redirect:/chefs";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/chefs";
    }
}