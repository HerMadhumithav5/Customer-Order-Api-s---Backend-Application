package com.ecom.customer_order.controller;

import com.ecom.customer_order.model.Customer;
import com.ecom.customer_order.service.CustomerService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Tag(name = "Customer API", description = "Operations related to customers")
@RequestMapping("/api/customer")
public class CustomerController {

    @Autowired
    private CustomerService service;

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public List<Customer> getAllCustomers() {
        return service.getAllCustomers();
    }

    @GetMapping("/{customerid}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public Customer getCustomerById(@PathVariable Long customerid) {
        return service.getCustomerById(customerid);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public ResponseEntity<String> addCustomer(@RequestBody Customer customer) {
        service.createCustomer(customer);
        return ResponseEntity.ok("Customer saved successfully");
    }

    @DeleteMapping("/{customerid}")
    @PreAuthorize("hasAnyRole('ADMIN','CUSTOMER')")
    public void deleteCustomer(@PathVariable Long customerid) {
        service.deleteCustomer(customerid);
    }
}
