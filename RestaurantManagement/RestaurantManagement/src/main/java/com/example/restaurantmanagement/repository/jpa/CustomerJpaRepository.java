// CustomerJpaRepository.java
package com.example.restaurantmanagement.repository.jpa;
import com.example.restaurantmanagement.model.Customer;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("mysql")
public interface CustomerJpaRepository extends JpaRepository<Customer, Long> {}