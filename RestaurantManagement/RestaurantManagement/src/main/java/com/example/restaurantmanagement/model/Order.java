package com.example.restaurantmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@jakarta.persistence.Table(name = "orders")
public class Order implements Identifiable<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "table_id", nullable = false)
    private Table table;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "order_menu_items",
            joinColumns = @JoinColumn(name = "order_id"),
            inverseJoinColumns = @JoinColumn(name = "menu_item_id")
    )
    private List<MenuItem> items = new ArrayList<>();

    @Column(name = "order_time", nullable = false)
    private LocalDateTime orderTime = LocalDateTime.now();

    @NotNull(message = "Statusul comenzii este obligatoriu")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private OrderStatus status = OrderStatus.OPEN;

    @Column(name = "total_amount", nullable = false)
    private double totalAmount;

    public Order() {}

    public Order(Long id, Customer customer, Table table, List<MenuItem> items, LocalDateTime orderTime, OrderStatus status) {
        this.id = id;
        this.customer = customer;
        this.table = table;
        this.items = items != null ? items : new ArrayList<>();
        this.orderTime = orderTime != null ? orderTime : LocalDateTime.now();
        this.status = status != null ? status : OrderStatus.OPEN;
        recalculateTotal();
    }

    public void recalculateTotal() {
        this.totalAmount = (items == null) ? 0.0 :
                items.stream().mapToDouble(MenuItem::getPrice).sum();
    }

    @Override public Long getId() { return id; }
    @Override public void setId(Long id) { this.id = id; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
    public Table getTable() { return table; }
    public void setTable(Table table) { this.table = table; }
    public List<MenuItem> getItems() { return items; }
    public void setItems(List<MenuItem> items) {
        this.items = items != null ? items : new ArrayList<>();
        recalculateTotal();
    }
    public LocalDateTime getOrderTime() { return orderTime; }
    public void setOrderTime(LocalDateTime orderTime) { this.orderTime = orderTime; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
}