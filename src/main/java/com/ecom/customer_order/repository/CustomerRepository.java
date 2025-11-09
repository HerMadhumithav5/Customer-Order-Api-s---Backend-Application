package com.ecom.customer_order.repository;

import com.ecom.customer_order.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
//to perform database operations as a built-in function we use JPARepository
public interface CustomerRepository extends JpaRepository<Customer,Long>
{

}
