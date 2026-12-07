package com.example.restaurantmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@jakarta.persistence.Table(name = "chefs")
public class Chef implements Identifiable<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Numele bucatarului este obligatoriu")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Specializarea este obligatorie")
    @Column(nullable = false)
    private String specialty;

    @Min(value = 0, message = "Experienta nu poate fi negativa")
    @Column(name = "experience_years", nullable = false)
    private int experienceYears;

    public Chef() {}

    public Chef(Long id, String name, String specialty, int experienceYears) {
        this.id = id;
        this.name = name;
        this.specialty = specialty;
        this.experienceYears = experienceYears;
    }

    @Override public Long getId() { return id; }
    @Override public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
    public int getExperienceYears() { return experienceYears; }
    public void setExperienceYears(int experienceYears) { this.experienceYears = experienceYears; }
}