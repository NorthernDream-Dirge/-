package com.petstore.service;

import com.petstore.dao.SuppliesOrderMapper;
import com.petstore.dao.SuppliesOrderItemMapper;
import com.petstore.entity.SuppliesOrder;
import com.petstore.entity.SuppliesOrderItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SuppliesOrderService {

    @Autowired
    private SuppliesOrderMapper suppliesOrderMapper;

    @Autowired
    private SuppliesOrderItemMapper suppliesOrderItemMapper;

    @Autowired
    private PetSuppliesService petSuppliesService;

    public List<SuppliesOrder> getAllOrders() {
        List<SuppliesOrder> orders = suppliesOrderMapper.findAll();
        for (SuppliesOrder order : orders) {
            List<SuppliesOrderItem> items = suppliesOrderItemMapper.findByOrderId(order.getId());
            order.setOrderItems(items);
        }
        return orders;
    }

    public SuppliesOrder getOrderById(Long id) {
        SuppliesOrder order = suppliesOrderMapper.findById(id);
        if (order != null) {
            List<SuppliesOrderItem> items = suppliesOrderItemMapper.findByOrderId(order.getId());
            order.setOrderItems(items);
        }
        return order;
    }

    @Transactional
    public void addOrder(SuppliesOrder order, List<SuppliesOrderItem> orderItems) {
        // 插入订单
        suppliesOrderMapper.insert(order);

        // 插入订单明细并更新库存
        for (SuppliesOrderItem item : orderItems) {
            item.setOrderId(order.getId());
            suppliesOrderItemMapper.insert(item);

            // 减少库存
            petSuppliesService.decreaseStock(item.getSuppliesId(), item.getQuantity());
        }
    }

    public void updateOrder(SuppliesOrder order) {
        suppliesOrderMapper.update(order);
    }

    @Transactional
    public void deleteOrder(Long id) {
        suppliesOrderItemMapper.deleteByOrderId(id);
        suppliesOrderMapper.delete(id);
    }
}