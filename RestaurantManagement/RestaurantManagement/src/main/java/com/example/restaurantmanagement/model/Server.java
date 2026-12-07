package com.example.restaurantmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@jakarta.persistence.Table(name = "servers")
public class Server implements Identifiable<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Numele ospatarului este obligatoriu")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Tura este obligatorie")
    @Column(nullable = false)
    private String shift;

    @Positive(message = "Tariful orar trebuie sa fie pozitiv")
    @Column(name = "hourly_rate", nullable = false)
    private double hourlyRate;

    public Server() {}

    public Server(Long id, String name, String shift, double hourlyRate) {
        this.id = id;
        this.name = name;
        this.shift = shift;
        this.hourlyRate = hourlyRate;
    }

    @Override public Long getId() { return id; }
    @Override public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getShift() { return shift; }
    public void setShift(String shift) { this.shift = shift; }
    public double getHourlyRate() { return hourlyRate; }
    public void setHourlyRate(double hourlyRate) { this.hourlyRate = hourlyRate; }
}