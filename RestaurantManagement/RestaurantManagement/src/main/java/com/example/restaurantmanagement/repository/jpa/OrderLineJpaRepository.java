package com.example.restaurantmanagement.repository.jpa;

import com.example.restaurantmanagement.model.OrderLine;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("mysql")
public interface OrderLineJpaRepository extends JpaRepository<OrderLine, Long> {
}