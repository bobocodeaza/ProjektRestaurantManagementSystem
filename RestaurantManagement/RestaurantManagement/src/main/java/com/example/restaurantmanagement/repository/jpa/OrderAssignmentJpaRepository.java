// OrderAssignmentJpaRepository.java
package com.example.restaurantmanagement.repository.jpa;
import com.example.restaurantmanagement.model.OrderAssignment;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("mysql")
public interface OrderAssignmentJpaRepository extends JpaRepository<OrderAssignment, Long> {}