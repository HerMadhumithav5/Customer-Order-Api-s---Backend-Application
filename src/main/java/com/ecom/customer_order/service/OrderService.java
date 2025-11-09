package com.ecom.customer_order.service;

import com.ecom.customer_order.exception.ResourceNotFoundException;
import com.ecom.customer_order.model.Order;
import com.ecom.customer_order.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {
    @Autowired
    private OrderRepository repository;

    public Order addOrder(Order order)
    {
        return repository.save(order);
    }

    public List<Order> getAllOrders()
    {
        return repository.findAll();
    }

    public Order getOrderById(Long orderid)
    {
        return repository.findById(orderid)
                .orElseThrow(() ->new ResourceNotFoundException("Order Not Found"));
    }

    public void deleteOrder(Long orderid)
    {
        repository.deleteById(orderid);
    }
}
