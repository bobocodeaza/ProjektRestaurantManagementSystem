package com.example.restaurantmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@jakarta.persistence.Table(name = "menu_items")
public class MenuItem implements Identifiable<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Denumirea preparatului este obligatorie")
    @Column(nullable = false)
    private String name;

    @Column(length = 500)
    private String description;

    @Positive(message = "Pretul trebuie sa fie pozitiv")
    @Column(nullable = false)
    private double price;

    @NotNull(message = "Categoria este obligatorie")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private MenuCategory category;

    public MenuItem() {}

    public MenuItem(Long id, String name, String description, double price, MenuCategory category) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.category = category;
    }

    @Override public Long getId() { return id; }
    @Override public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public MenuCategory getCategory() { return category; }
    public void setCategory(MenuCategory category) { this.category = category; }
}