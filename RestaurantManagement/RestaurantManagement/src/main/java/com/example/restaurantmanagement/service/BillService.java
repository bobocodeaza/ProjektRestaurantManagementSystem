package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.BusinessValidationException;
import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.Bill;
import com.example.restaurantmanagement.model.Order;
import com.example.restaurantmanagement.model.PaymentMethod;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BillService {

    private final IRepository<Bill, Long> billRepository;
    private final OrderService orderService;

    public BillService(IRepository<Bill, Long> billRepository, OrderService orderService) {
        this.billRepository = billRepository;
        this.orderService = orderService;
    }

    public List<Bill> getAll() {
        return billRepository.findAll();
    }

    public Bill getById(Long id) {
        return billRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura cu ID " + id + " nu exista."));
    }

    public Bill saveBill(Long id, String billNumber, Long orderId, PaymentMethod paymentMethod, boolean paid) {
        if (billNumber == null || billNumber.isBlank()) {
            throw new BusinessValidationException("Numarul facturii este obligatoriu.");
        }
        Order order = orderService.getById(orderId);
        boolean orderAlreadyBilled = billRepository.findAll().stream()
                .anyMatch(b -> b.getOrder().getId().equals(orderId) && !b.getId().equals(id));
        if (orderAlreadyBilled) {
            throw new BusinessValidationException("Comanda #" + orderId + " are deja o factura emisa.");
        }

        Bill bill = (id != null) ? getById(id) : new Bill();
        bill.setBillNumber(billNumber);
        bill.setOrder(order);
        bill.setTotalAmount(order.getTotalAmount());
        bill.setPaymentMethod(paymentMethod);
        bill.setPaid(paid);
        if (bill.getIssuedAt() == null) {
            bill.setIssuedAt(LocalDateTime.now());
        }
        return billRepository.save(bill);
    }

    public void delete(Long id) {
        if (!billRepository.existsById(id)) {
            throw new ResourceNotFoundException("Factura cu ID " + id + " nu exista.");
        }
        billRepository.deleteById(id);
    }
}