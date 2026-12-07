package com.example.restaurantmanagement.config;

import com.example.restaurantmanagement.model.*;
import com.example.restaurantmanagement.repository.IRepository;
import com.example.restaurantmanagement.repository.InFileRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
@Profile("file")
public class FileRepositoryConfig {

    @Value("${app.file.storage-dir:src/main/resources/data}")
    private String storageDir;

    @Bean public IRepository<Customer, Long> customerRepository() { return new InFileRepository<>(storageDir, "customers.json", Customer.class); }
    @Bean public IRepository<Table, Long> tableRepository() { return new InFileRepository<>(storageDir, "tables.json", Table.class); }
    @Bean public IRepository<MenuItem, Long> menuItemRepository() { return new InFileRepository<>(storageDir, "menu-items.json", MenuItem.class); }
    @Bean public IRepository<Chef, Long> chefRepository() { return new InFileRepository<>(storageDir, "chefs.json", Chef.class); }
    @Bean public IRepository<Server, Long> serverRepository() { return new InFileRepository<>(storageDir, "servers.json", Server.class); }
    @Bean public IRepository<Order, Long> orderRepository() { return new InFileRepository<>(storageDir, "orders.json", Order.class); }
    @Bean public IRepository<Bill, Long> billRepository() { return new InFileRepository<>(storageDir, "bills.json", Bill.class); }
    @Bean public IRepository<OrderAssignment, Long> orderAssignmentRepository() { return new InFileRepository<>(storageDir, "order-assignments.json", OrderAssignment.class); }
    @Bean
    public IRepository<OrderLine, Long> orderLineRepository() {
        return new InFileRepository<>(storageDir, "order-lines.json", OrderLine.class);
    }
}