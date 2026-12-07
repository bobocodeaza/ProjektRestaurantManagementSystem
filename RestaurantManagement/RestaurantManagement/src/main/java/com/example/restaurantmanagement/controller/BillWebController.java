package com.example.restaurantmanagement.controller;

import com.example.restaurantmanagement.model.Bill;
import com.example.restaurantmanagement.model.PaymentMethod;
import com.example.restaurantmanagement.service.BillService;
import com.example.restaurantmanagement.service.OrderService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/bills")
public class BillWebController {

    private final BillService billService;
    private final OrderService orderService;

    public BillWebController(BillService billService, OrderService orderService) {
        this.billService = billService;
        this.orderService = orderService;
    }

    @GetMapping
    public String list(Model model) {
        populateModel(model, new Bill());
        return "bills";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        populateModel(model, billService.getById(id));
        return "bills";
    }

    @PostMapping("/save")
    public String save(@RequestParam(required = false) Long id,
                       @RequestParam String billNumber,
                       @RequestParam Long orderId,
                       @RequestParam PaymentMethod paymentMethod,
                       @RequestParam(defaultValue = "false") boolean paid) {
        billService.saveBill(id, billNumber, orderId, paymentMethod, paid);
        return "redirect:/bills";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        billService.delete(id);
        return "redirect:/bills";
    }

    private void populateModel(Model model, Bill billForm) {
        model.addAttribute("bills", billService.getAll());
        model.addAttribute("billForm", billForm);
        model.addAttribute("orders", orderService.getAll());
        model.addAttribute("paymentMethods", PaymentMethod.values());
    }
}