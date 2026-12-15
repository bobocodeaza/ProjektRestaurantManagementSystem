package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.BusinessValidationException;
import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.Customer;
import com.example.restaurantmanagement.model.Order;
import com.example.restaurantmanagement.model.OrderStatus;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class CustomerService {

    private final IRepository<Customer, Long> customerRepository;
    private final IRepository<Order, Long> orderRepository;

    public CustomerService(IRepository<Customer, Long> customerRepository,
                           IRepository<Order, Long> orderRepository) {
        this.customerRepository = customerRepository;
        this.orderRepository = orderRepository;
    }

    public List<Customer> getAll() {
        return customerRepository.findAll();
    }

    public Customer getById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Clientul cu ID " + id + " nu a fost gasit."));
    }

    public Customer save(Customer customer) {
        boolean duplicateEmail = customerRepository.findAll().stream()
                .anyMatch(c -> c.getEmail() != null
                        && c.getEmail().equalsIgnoreCase(customer.getEmail())
                        && !Objects.equals(c.getId(), customer.getId()));

        if (duplicateEmail) {
            throw new BusinessValidationException(
                    "Email duplicat",
                    "Exista deja un client inregistrat cu adresa de email " + customer.getEmail() + "."
            );
        }

        return customerRepository.save(customer);
    }

    public void delete(Long id) {
        Customer customer = getById(id);

        long openOrders = orderRepository.findAll().stream()
                .filter(o -> o.getCustomer() != null && o.getCustomer().getId().equals(id))
                .filter(o -> o.getStatus() == OrderStatus.OPEN)
                .count();

        if (openOrders > 0) {
            throw new BusinessValidationException(
                    "Clientul are comenzi DESCHISE",
                    "Clientul " + customer.getName() + " are " + openOrders +
                            " comanda/comenzi deschise (OPEN) si nu poate fi sters!"
            );
        }

        boolean hasAnyOrders = orderRepository.findAll().stream()
                .anyMatch(o -> o.getCustomer() != null && o.getCustomer().getId().equals(id));
        if (hasAnyOrders) {
            throw new BusinessValidationException(
                    "Client cu istoric de comenzi",
                    "Clientul " + customer.getName() + " are comenzi inregistrate in sistem si nu poate fi sters."
            );
        }

        customerRepository.deleteById(id);
    }
}