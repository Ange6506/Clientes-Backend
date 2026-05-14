package com.example.backend.service;

import com.example.backend.entity.Order;
import com.example.backend.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository repository;

    public OrderService(OrderRepository repository) {
        this.repository = repository;
    }

    public List<Order> getAll() {
        return repository.findAll();
    }

    public Order getById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Order save(Order order) {
        return repository.save(order);
    }

    public Order update(Long id, Order order) {

        Order existing = repository.findById(id).orElse(null);

        if (existing != null) {
            existing.setOrderNumber(order.getOrderNumber());
            existing.setStatus(order.getStatus());
            existing.setTotalAmount(order.getTotalAmount());
            existing.setNotes(order.getNotes());

            return repository.save(existing);
        }

        return null;
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}