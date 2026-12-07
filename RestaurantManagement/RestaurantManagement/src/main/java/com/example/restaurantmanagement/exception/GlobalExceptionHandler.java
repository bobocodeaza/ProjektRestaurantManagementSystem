package com.example.restaurantmanagement.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, Model model) {
        model.addAttribute("errorTitle", "Resursa nu a fost gasita (404)");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(BusinessValidationException.class)
    public String handleBusinessError(BusinessValidationException ex, Model model) {
        model.addAttribute("errorTitle", "Eroare de validare business");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGenericError(Exception ex, Model model) {
        model.addAttribute("errorTitle", "Eroare neasteptata");
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }
}