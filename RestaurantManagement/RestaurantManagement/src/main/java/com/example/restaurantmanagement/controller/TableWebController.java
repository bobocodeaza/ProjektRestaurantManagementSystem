package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Table;
import com.example.restaurantmanagement.service.TableService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/tables")
public class TableWebController {

    private final TableService tableService;

    public TableWebController(TableService tableService) {
        this.tableService = tableService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String status,
                       @RequestParam(required = false) Integer minCapacity,
                       @RequestParam(required = false) String sortBy,
                       Model model) {
        List<Table> tables = tableService.getAll();

        if ("FREE".equals(status)) {
            tables = tables.stream().filter(t -> !t.isOccupiedStatus()).toList();
        } else if ("OCCUPIED".equals(status)) {
            tables = tables.stream().filter(Table::isOccupiedStatus).toList();
        }

        if (minCapacity != null && minCapacity > 0) {
            tables = tables.stream().filter(t -> t.getCapacity() >= minCapacity).toList();
        }

        if ("number_asc".equals(sortBy)) {
            tables = tables.stream().sorted(Comparator.comparingInt(Table::getNumber)).toList();
        } else if ("number_desc".equals(sortBy)) {
            tables = tables.stream().sorted(Comparator.comparingInt(Table::getNumber).reversed()).toList();
        } else if ("capacity_desc".equals(sortBy)) {
            tables = tables.stream().sorted(Comparator.comparingInt(Table::getCapacity).reversed()).toList();
        } else if ("capacity_asc".equals(sortBy)) {
            tables = tables.stream().sorted(Comparator.comparingInt(Table::getCapacity)).toList();
        }

        model.addAttribute("tables", tables);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("minCapacity", minCapacity);
        model.addAttribute("sortBy", sortBy);
        if (!model.containsAttribute("tableForm")) {
            model.addAttribute("tableForm", new Table());
        }
        return "tables";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("tableForm") Table table,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("tables", tableService.getAll());
            return "tables";
        }
        tableService.save(table);
        return "redirect:/tables";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("tableForm", tableService.getById(id));
        model.addAttribute("tables", tableService.getAll());
        return "tables";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        tableService.delete(id);
        return "redirect:/tables";
    }
}