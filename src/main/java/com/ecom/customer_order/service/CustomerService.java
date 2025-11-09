package com.ecom.customer_order.service;
import com.ecom.customer_order.exception.ResourceNotFoundException;
import com.ecom.customer_order.model.Customer;
import com.ecom.customer_order.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//to save a customer below the steps
public class CustomerService {
    @Autowired
    //Loading customer repository
    private CustomerRepository repository;
    //logic for adding customers
    public Customer createCustomer(Customer customer)
    {
        return repository.save(customer);
    }

    public List<Customer> getAllCustomers()
    {
        return repository.findAll();
    }

    public Customer getCustomerById(Long customerid)
    {
        return repository.findById(customerid)
                .orElseThrow(() ->new ResourceNotFoundException("Customer Not Found"));
    }

    public void deleteCustomer(Long customerid)
    {
        repository.deleteById(customerid);
    }

}

