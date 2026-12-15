package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Customer;
import com.example.restaurantmanagement.model.Order;
import com.example.restaurantmanagement.model.OrderStatus;
import com.example.restaurantmanagement.service.CustomerService;
import com.example.restaurantmanagement.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/customers")
public class CustomerWebController {

    private final CustomerService customerService;
    private final OrderService orderService;

    public CustomerWebController(CustomerService customerService, OrderService orderService) {
        this.customerService = customerService;
        this.orderService = orderService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String sortBy,
                       Model model) {
        List<Customer> customers = customerService.getAll();
        List<Order> allOrders = orderService.getAll();

        Map<Long, Long> orderCounts = buildOrderCounts(customers, allOrders);
        Map<Long, Long> openOrderCounts = buildOpenOrderCounts(customers, allOrders);

        if (keyword != null && !keyword.isBlank()) {
            String q = keyword.toLowerCase().trim();
            customers = customers.stream()
                    .filter(c -> (c.getName() != null && c.getName().toLowerCase().contains(q))
                            || (c.getEmail() != null && c.getEmail().toLowerCase().contains(q)))
                    .toList();
        }

        if ("name_asc".equals(sortBy)) {
            customers = customers.stream()
                    .sorted(Comparator.comparing(Customer::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)))
                    .toList();
        } else if ("name_desc".equals(sortBy)) {
            customers = customers.stream()
                    .sorted(Comparator.comparing(Customer::getName, Comparator.nullsLast(String.CASE_INSENSITIVE_ORDER)).reversed())
                    .toList();
        } else if ("orders_desc".equals(sortBy)) {
            customers = customers.stream()
                    .sorted(Comparator.comparingLong((Customer c) -> orderCounts.getOrDefault(c.getId(), 0L)).reversed())
                    .toList();
        } else if ("orders_asc".equals(sortBy)) {
            customers = customers.stream()
                    .sorted(Comparator.comparingLong(c -> orderCounts.getOrDefault(c.getId(), 0L)))
                    .toList();
        }

        model.addAttribute("customers", customers);
        model.addAttribute("orderCounts", orderCounts);
        model.addAttribute("openOrderCounts", openOrderCounts);
        model.addAttribute("keyword", keyword);
        model.addAttribute("sortBy", sortBy);
        if (!model.containsAttribute("customerForm")) {
            model.addAttribute("customerForm", new Customer());
        }
        return "customers";
    }

    @GetMapping("/{id}/details")
    public String details(@PathVariable Long id, Model model) {
        Customer customer = customerService.getById(id);
        List<Order> customerOrders = orderService.getAll().stream()
                .filter(o -> o.getCustomer() != null && o.getCustomer().getId().equals(id))
                .toList();
        double totalSpent = customerOrders.stream()
                .mapToDouble(Order::getTotalAmount)
                .sum();

        model.addAttribute("customer", customer);
        model.addAttribute("orders", customerOrders);
        model.addAttribute("totalSpent", totalSpent);
        return "customer-details";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("customerForm") Customer customer,
                       BindingResult bindingResult,
                       Model model) {
        if (bindingResult.hasErrors()) {
            List<Customer> customers = customerService.getAll();
            List<Order> allOrders = orderService.getAll();
            model.addAttribute("customers", customers);
            model.addAttribute("orderCounts", buildOrderCounts(customers, allOrders));
            model.addAttribute("openOrderCounts", buildOpenOrderCounts(customers, allOrders));
            return "customers";
        }
        customerService.save(customer);
        return "redirect:/customers";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        List<Customer> customers = customerService.getAll();
        List<Order> allOrders = orderService.getAll();
        model.addAttribute("customerForm", customerService.getById(id));
        model.addAttribute("customers", customers);
        model.addAttribute("orderCounts", buildOrderCounts(customers, allOrders));
        model.addAttribute("openOrderCounts", buildOpenOrderCounts(customers, allOrders));
        return "customers";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        customerService.delete(id);
        return "redirect:/customers";
    }

    private Map<Long, Long> buildOrderCounts(List<Customer> customers, List<Order> allOrders) {
        return customers.stream().collect(Collectors.toMap(
                Customer::getId,
                c -> allOrders.stream()
                        .filter(o -> o.getCustomer() != null && o.getCustomer().getId().equals(c.getId()))
                        .count()
        ));
    }

    private Map<Long, Long> buildOpenOrderCounts(List<Customer> customers, List<Order> allOrders) {
        return customers.stream().collect(Collectors.toMap(
                Customer::getId,
                c -> allOrders.stream()
                        .filter(o -> o.getCustomer() != null && o.getCustomer().getId().equals(c.getId()))
                        .filter(o -> o.getStatus() == OrderStatus.OPEN)
                        .count()
        ));
    }
}