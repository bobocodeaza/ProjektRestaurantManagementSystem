// OrderJpaRepository.java
package com.example.restaurantmanagement.repository.jpa;
import com.example.restaurantmanagement.model.Order;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("mysql")
public interface OrderJpaRepository extends JpaRepository<Order, Long> {}