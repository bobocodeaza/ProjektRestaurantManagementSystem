package com.example.restaurantmanagement.config;

import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@Configuration
@Profile("mysql")
@EntityScan(basePackages = "com.example.restaurantmanagement.model")
@EnableJpaRepositories(basePackages = "com.example.restaurantmanagement.repository.mysql")
public class MySqlJpaConfig {
}