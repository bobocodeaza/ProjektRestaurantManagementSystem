package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.MenuCategory;
import com.example.restaurantmanagement.model.MenuItem;
import com.example.restaurantmanagement.service.MenuItemService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/menu-items")
public class MenuItemWebController {

    private final MenuItemService service;

    public MenuItemWebController(MenuItemService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("menuItems", service.getAll());
        model.addAttribute("menuItemForm", new MenuItem());
        model.addAttribute("categories", MenuCategory.values());
        return "menu-items";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("menuItems", service.getAll());
        model.addAttribute("menuItemForm", service.getById(id));
        model.addAttribute("categories", MenuCategory.values());
        return "menu-items";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("menuItemForm") MenuItem menuItem,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("menuItems", service.getAll());
            model.addAttribute("categories", MenuCategory.values());
            return "menu-items";
        }
        service.save(menuItem);
        return "redirect:/menu-items";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/menu-items";
    }
}