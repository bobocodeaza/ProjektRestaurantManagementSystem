package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.RestaurantApplication;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ProfileSwitchController {

    @PostMapping("/switch-profile")
    public String switchProfile(@RequestParam String profile) {
        if ("memory".equals(profile) || "file".equals(profile) || "mysql".equals(profile)) {
            RestaurantApplication.restartWithProfile(profile);
        }
        return "restarting";
    }
}