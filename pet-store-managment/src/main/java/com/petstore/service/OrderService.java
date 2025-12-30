package com.petstore.service;

import com.petstore.dao.OrderMapper;
import com.petstore.entity.Order;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    private OrderMapper orderMapper;

    public List<Order> getAllOrders() {
        return orderMapper.findAll();
    }

    public Order getOrderById(Long id) {
        return orderMapper.findById(id);
    }

    public void addOrder(Order order) {
        orderMapper.insert(order);
    }

    public void updateOrderStatus(Long id, String status) {
        orderMapper.updateStatus(id, status);
    }
}