package com.ecom.customer_order.controller;

import com.ecom.customer_order.model.Order;
import com.ecom.customer_order.service.OrderService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name="Order API",description="operation related to orders")
@RequestMapping("/orders")
public class OrderController {
    @Autowired

    OrderService orderService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    //method to add Order
    public ResponseEntity<String> addProduct(@RequestBody Order order)
    {
        orderService.addOrder(order);
        return ResponseEntity.ok("Order Saved successfully");
    }
    @GetMapping
    //method to get all Orders
    public List<Order> getAllOrders()
    {
        return orderService.getAllOrders();
    }
    @GetMapping("/{productid}")
    //method to get single Order by id
    public Order getOrderById(@PathVariable Long productid)
    {
        return  orderService.getOrderById(productid);
    }
    @DeleteMapping("/{productid}")
    //method to delete a single Order by id
    public void deleteOrder(@PathVariable Long productid)
    {
        orderService.deleteOrder(productid);
    }

}
