// TableJpaRepository.java
package com.example.restaurantmanagement.repository.jpa;
import com.example.restaurantmanagement.model.Table;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.JpaRepository;

@Profile("mysql")
public interface TableJpaRepository extends JpaRepository<Table, Long> {}