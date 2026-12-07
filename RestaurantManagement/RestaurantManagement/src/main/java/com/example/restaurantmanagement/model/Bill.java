package com.example.restaurantmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

@Entity
@jakarta.persistence.Table(name = "bills")
public class Bill implements Identifiable<Long> {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Numarul facturii este obligatoriu")
    @Column(name = "bill_number", nullable = false)
    private String billNumber;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @PositiveOrZero(message = "Suma totala nu poate fi negativa")
    @Column(name = "total_amount", nullable = false)
    private double totalAmount;

    @NotNull(message = "Metoda de plata este obligatorie")
    @Enumerated(EnumType.STRING)
    @Column(name = "payment_method", nullable = false)
    private PaymentMethod paymentMethod = PaymentMethod.CARD;

    @Column(nullable = false)
    private boolean paid;

    @Column(name = "issued_at", nullable = false)
    private LocalDateTime issuedAt = LocalDateTime.now();

    public Bill() {}

    public Bill(Long id, String billNumber, Order order, double totalAmount, PaymentMethod paymentMethod, boolean paid, LocalDateTime issuedAt) {
        this.id = id;
        this.billNumber = billNumber;
        this.order = order;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.paid = paid;
        this.issuedAt = issuedAt != null ? issuedAt : LocalDateTime.now();
    }

    @Override public Long getId() { return id; }
    @Override public void setId(Long id) { this.id = id; }
    public String getBillNumber() { return billNumber; }
    public void setBillNumber(String billNumber) { this.billNumber = billNumber; }
    public Order getOrder() { return order; }
    public void setOrder(Order order) { this.order = order; }
    public double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(double totalAmount) { this.totalAmount = totalAmount; }
    public PaymentMethod getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(PaymentMethod paymentMethod) { this.paymentMethod = paymentMethod; }
    public boolean isPaid() { return paid; }
    public void setPaid(boolean paid) { this.paid = paid; }
    public LocalDateTime getIssuedAt() { return issuedAt; }
    public void setIssuedAt(LocalDateTime issuedAt) { this.issuedAt = issuedAt; }
}