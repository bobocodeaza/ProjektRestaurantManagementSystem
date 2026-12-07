package com.example.restaurantmanagement.config;

import com.example.restaurantmanagement.model.*;
import com.example.restaurantmanagement.repository.IRepository;
import com.example.restaurantmanagement.repository.jpa.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("mysql")
public class MysqlRepositoryConfig {

    @Bean public IRepository<Customer, Long> customerRepository(CustomerJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean public IRepository<Table, Long> tableRepository(TableJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean public IRepository<MenuItem, Long> menuItemRepository(MenuItemJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean public IRepository<Chef, Long> chefRepository(ChefJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean public IRepository<Server, Long> serverRepository(ServerJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean public IRepository<Order, Long> orderRepository(OrderJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean public IRepository<Bill, Long> billRepository(BillJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean public IRepository<OrderAssignment, Long> orderAssignmentRepository(OrderAssignmentJpaRepository jpa) { return new JpaRepositoryAdapter<>(jpa); }
    @Bean
    public IRepository<OrderLine, Long> orderLineRepository(OrderLineJpaRepository jpa) {
        return new JpaRepositoryAdapter<>(jpa);
    }
}