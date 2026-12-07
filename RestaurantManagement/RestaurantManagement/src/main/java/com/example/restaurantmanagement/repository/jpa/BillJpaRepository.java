// BillJpaRepository.java
package com.example.restaurantmanagement.repository.jpa;
import com.example.restaurantmanagement.model.Bill;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("mysql")
public interface BillJpaRepository extends JpaRepository<Bill, Long> {}