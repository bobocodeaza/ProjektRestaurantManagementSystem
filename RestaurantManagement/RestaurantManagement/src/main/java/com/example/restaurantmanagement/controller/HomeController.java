package com.example.restaurantmanagement.controller;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final Environment environment;

    public HomeController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/")
    public String home(Model model) {
        String[] profiles = environment.getActiveProfiles();
        model.addAttribute("activeProfile", profiles.length > 0 ? String.join(", ", profiles) : "default");
        return "index";
    }
}