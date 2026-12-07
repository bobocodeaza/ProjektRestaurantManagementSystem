package com.example.restaurantmanagement.service;

import com.example.restaurantmanagement.exception.ResourceNotFoundException;
import com.example.restaurantmanagement.model.*;
import com.example.restaurantmanagement.repository.IRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderAssignmentService {

    private final IRepository<OrderAssignment, Long> assignmentRepository;
    private final OrderService orderService;
    private final ChefService chefService;
    private final ServerService serverService;

    public OrderAssignmentService(IRepository<OrderAssignment, Long> assignmentRepository,
                                  OrderService orderService,
                                  ChefService chefService,
                                  ServerService serverService) {
        this.assignmentRepository = assignmentRepository;
        this.orderService = orderService;
        this.chefService = chefService;
        this.serverService = serverService;
    }

    public List<OrderAssignment> getAll() {
        return assignmentRepository.findAll();
    }

    public OrderAssignment getById(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Alocarea cu ID " + id + " nu exista."));
    }

    public OrderAssignment saveAssignment(Long id, Long orderId, Long chefId, Long serverId, String notes) {
        Order order = orderService.getById(orderId);
        Chef chef = chefService.getById(chefId);
        Server server = serverService.getById(serverId);

        OrderAssignment assignment = (id != null) ? getById(id) : new OrderAssignment();
        assignment.setOrder(order);
        assignment.setChef(chef);
        assignment.setServer(server);
        assignment.setNotes(notes);
        if (assignment.getAssignedAt() == null) {
            assignment.setAssignedAt(LocalDateTime.now());
        }
        return assignmentRepository.save(assignment);
    }

    public void delete(Long id) {
        if (!assignmentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Alocarea cu ID " + id + " nu exista.");
        }
        assignmentRepository.deleteById(id);
    }
}