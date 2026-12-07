package com.example.restaurantmanagement.config;

import com.example.restaurantmanagement.model.*;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    private final IRepository<Customer, Long> customerRepo;
    private final IRepository<Table, Long> tableRepo;
    private final IRepository<MenuItem, Long> menuItemRepo;
    private final IRepository<Chef, Long> chefRepo;
    private final IRepository<Server, Long> serverRepo;
    private final IRepository<Order, Long> orderRepo;
    private final IRepository<Bill, Long> billRepo;
    private final IRepository<OrderAssignment, Long> assignmentRepo;

    public DataInitializer(IRepository<Customer, Long> customerRepo,
                           IRepository<Table, Long> tableRepo,
                           IRepository<MenuItem, Long> menuItemRepo,
                           IRepository<Chef, Long> chefRepo,
                           IRepository<Server, Long> serverRepo,
                           IRepository<Order, Long> orderRepo,
                           IRepository<Bill, Long> billRepo,
                           IRepository<OrderAssignment, Long> assignmentRepo) {
        this.customerRepo = customerRepo;
        this.tableRepo = tableRepo;
        this.menuItemRepo = menuItemRepo;
        this.chefRepo = chefRepo;
        this.serverRepo = serverRepo;
        this.orderRepo = orderRepo;
        this.billRepo = billRepo;
        this.assignmentRepo = assignmentRepo;
    }

    @Override
    public void run(String... args) {
        List<Customer> customers = new ArrayList<>();
        if (customerRepo.count() == 0) {
            for (int i = 1; i <= 10; i++) {
                customers.add(customerRepo.save(new Customer(
                        null,
                        "Client " + i,
                        "client" + i + "@restaurant.ro",
                        "074010020" + (i % 10),
                        LocalDate.of(1990 + (i % 10), (i % 12) + 1, (i % 27) + 1)
                )));
            }
        } else {
            customers = customerRepo.findAll();
        }

        List<Table> tables = new ArrayList<>();
        if (tableRepo.count() == 0) {
            for (int i = 1; i <= 10; i++) {
                tables.add(tableRepo.save(new Table(null, i, (i % 4 + 1) * 2, i % 3 == 0)));
            }
        } else {
            tables = tableRepo.findAll();
        }

        List<MenuItem> menuItems = new ArrayList<>();
        if (menuItemRepo.count() == 0) {
            MenuCategory[] cats = MenuCategory.values();
            for (int i = 1; i <= 10; i++) {
                menuItems.add(menuItemRepo.save(new MenuItem(
                        null,
                        "Preparat #" + i,
                        "Descriere detaliata pentru preparatul #" + i,
                        18.0 + (i * 4.5),
                        cats[i % cats.length]
                )));
            }
        } else {
            menuItems = menuItemRepo.findAll();
        }

        List<Chef> chefs = new ArrayList<>();
        if (chefRepo.count() == 0) {
            String[] specs = {"Grill", "Paste & Risotto", "Patiserie", "Peste", "Bucatarie Traditionala"};
            for (int i = 1; i <= 10; i++) {
                chefs.add(chefRepo.save(new Chef(null, "Chef Andrei " + i, specs[i % specs.length], 2 + i)));
            }
        } else {
            chefs = chefRepo.findAll();
        }

        List<Server> servers = new ArrayList<>();
        if (serverRepo.count() == 0) {
            String[] shifts = {"Dimineata", "Dupa-amiaza", "Seara"};
            for (int i = 1; i <= 10; i++) {
                servers.add(serverRepo.save(new Server(null, "Ospatar Elena " + i, shifts[i % shifts.length], 22.0 + i)));
            }
        } else {
            servers = serverRepo.findAll();
        }

        List<Order> orders = new ArrayList<>();
        if (orderRepo.count() == 0) {
            OrderStatus[] statuses = OrderStatus.values();
            for (int i = 0; i < 10; i++) {
                List<MenuItem> selected = List.of(menuItems.get(i), menuItems.get((i + 1) % 10));
                orders.add(orderRepo.save(new Order(
                        null,
                        customers.get(i),
                        tables.get(i),
                        selected,
                        LocalDateTime.now().minusHours(10 - i),
                        statuses[i % statuses.length]
                )));
            }
        } else {
            orders = orderRepo.findAll();
        }

        if (billRepo.count() == 0) {
            PaymentMethod[] methods = PaymentMethod.values();
            for (int i = 0; i < 10; i++) {
                Order ord = orders.get(i);
                billRepo.save(new Bill(
                        null,
                        "INV-2026-00" + (i + 1),
                        ord,
                        ord.getTotalAmount(),
                        methods[i % methods.length],
                        i % 2 == 0,
                        LocalDateTime.now().minusMinutes((10 - i) * 15L)
                ));
            }
        }

        if (assignmentRepo.count() == 0) {
            for (int i = 0; i < 10; i++) {
                assignmentRepo.save(new OrderAssignment(
                        null,
                        orders.get(i),
                        chefs.get(i),
                        servers.get(i),
                        LocalDateTime.now().minusMinutes((10 - i) * 20L),
                        "Prioritate standard - masa " + tables.get(i).getNumber()
                ));
            }
        }
    }
}