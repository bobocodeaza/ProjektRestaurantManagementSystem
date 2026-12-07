package com.example.restaurantmanagement.config;

import com.example.restaurantmanagement.model.*;
import com.example.restaurantmanagement.repository.IRepository;
import com.example.restaurantmanagement.repository.InMemoryRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("memory")
public class MemoryRepositoryConfig {

    @Bean public IRepository<Customer, Long> customerRepository() { return new InMemoryRepository<>(); }
    @Bean public IRepository<Table, Long> tableRepository() { return new InMemoryRepository<>(); }
    @Bean public IRepository<MenuItem, Long> menuItemRepository() { return new InMemoryRepository<>(); }
    @Bean public IRepository<Chef, Long> chefRepository() { return new InMemoryRepository<>(); }
    @Bean public IRepository<Server, Long> serverRepository() { return new InMemoryRepository<>(); }
    @Bean public IRepository<Order, Long> orderRepository() { return new InMemoryRepository<>(); }
    @Bean public IRepository<Bill, Long> billRepository() { return new InMemoryRepository<>(); }
    @Bean public IRepository<OrderAssignment, Long> orderAssignmentRepository() { return new InMemoryRepository<>(); }
    @Bean
    public IRepository<OrderLine, Long> orderLineRepository() {
        return new InMemoryRepository<>();
    }
}