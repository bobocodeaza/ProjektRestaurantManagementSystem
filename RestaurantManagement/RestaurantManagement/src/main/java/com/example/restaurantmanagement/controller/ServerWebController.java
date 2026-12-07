package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Server;
import com.example.restaurantmanagement.service.ServerService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/servers")
public class ServerWebController {

    private final ServerService service;

    public ServerWebController(ServerService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("servers", service.getAll());
        model.addAttribute("serverForm", new Server());
        return "servers";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("servers", service.getAll());
        model.addAttribute("serverForm", service.getById(id));
        return "servers";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("serverForm") Server server,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("servers", service.getAll());
            return "servers";
        }
        service.save(server);
        return "redirect:/servers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/servers";
    }
}