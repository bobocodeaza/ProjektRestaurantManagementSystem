// ChefJpaRepository.java
package com.example.restaurantmanagement.repository.jpa;
import com.example.restaurantmanagement.model.Chef;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("mysql")
public interface ChefJpaRepository extends JpaRepository<Chef, Long> {}