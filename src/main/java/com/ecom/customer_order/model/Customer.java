package com.ecom.customer_order.model;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
//Annotations to give additional information about the code
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "Customers")
public class Customer {
    @Id
    //autogenerating id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String name;
    private String email;
    //mapping customer and order
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)//cascade means whatever changes we are doing in customer should also reflect in the order cls for whuch we use cascadeall
    //to make customers keep track of the oders we use jsonmanagedreference
    @JsonManagedReference
    //to have orders as a collection inside a customer class we use collection type list
    private List<Order> orders;

}
