package com.example.restaurantmanagement.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<Void> handleNoResourceFound(NoResourceFoundException ex) {
        return ResponseEntity.notFound().build();
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public String handleNotFound(ResourceNotFoundException ex, Model model) {
        model.addAttribute("errorTitle", "Resursa nu a fost gasita (404)");
        model.addAttribute("errorMessage", ex.getMessage() != null ? ex.getMessage() : "Inregistrarea nu exista.");
        return "error";
    }

    @ExceptionHandler(BusinessValidationException.class)
    public String handleBusinessValidation(BusinessValidationException ex, Model model) {
        model.addAttribute("errorTitle", ex.getTitle());
        model.addAttribute("errorMessage", ex.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneric(Exception ex, Model model) {
        ex.printStackTrace();
        model.addAttribute("errorTitle", "Eroare: " + ex.getClass().getSimpleName());
        model.addAttribute("errorMessage", ex.getMessage() != null ? ex.getMessage() : "A aparut o eroare neasteptata.");
        return "error";
    }
}