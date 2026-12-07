package com.example.restaurantmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@jakarta.persistence.Table(name = "restaurant_tables")
public class Table implements Identifiable<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Min(value = 1, message = "Numarul mesei trebuie sa fie cel putin 1")
    @Column(name = "table_number", nullable = false)
    private int number;

    @Min(value = 1, message = "Capacitatea minima este 1 loc")
    @Max(value = 20, message = "Capacitatea maxima este 20 locuri")
    @Column(nullable = false)
    private int capacity;

    @Column(name = "occupied_status", nullable = false)
    private boolean occupiedStatus;

    public Table() {}

    public Table(Long id, int number, int capacity, boolean occupiedStatus) {
        this.id = id;
        this.number = number;
        this.capacity = capacity;
        this.occupiedStatus = occupiedStatus;
    }

    @Override public Long getId() { return id; }
    @Override public void setId(Long id) { this.id = id; }
    public int getNumber() { return number; }
    public void setNumber(int number) { this.number = number; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public boolean isOccupiedStatus() { return occupiedStatus; }
    public void setOccupiedStatus(boolean occupiedStatus) { this.occupiedStatus = occupiedStatus; }
}