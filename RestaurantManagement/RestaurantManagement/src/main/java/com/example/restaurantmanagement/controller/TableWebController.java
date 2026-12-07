package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Table;
import com.example.restaurantmanagement.service.TableService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/tables")
public class TableWebController {

    private final TableService service;

    public TableWebController(TableService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("tables", service.getAll());
        model.addAttribute("tableForm", new Table());
        return "tables";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("tables", service.getAll());
        model.addAttribute("tableForm", service.getById(id));
        return "tables";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("tableForm") Table table,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("tables", service.getAll());
            return "tables";
        }
        service.save(table);
        return "redirect:/tables";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/tables";
    }
}