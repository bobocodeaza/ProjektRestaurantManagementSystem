package com.example.restaurantmanagement.exception;

public class BusinessValidationException extends RuntimeException {
    private final String title;

    public BusinessValidationException(String message) {
        super(message);
        this.title = "Eroare de validare business";
    }

    public BusinessValidationException(String title, String message) {
        super(message);
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}