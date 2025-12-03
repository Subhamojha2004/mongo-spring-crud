package com.example.mongo_spring_final.service;


import com.example.mongo_spring_final.entity.Customer;
import com.example.mongo_spring_final.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    @Autowired
    private final CustomerRepository customerRepo;

    public CustomerService(CustomerRepository customerRepo) {
        this.customerRepo = customerRepo;
    }

    public List<Customer> getAllCustomers() {
        return customerRepo.findAll();
    }

    public Customer createCustomer(Customer c) {
        return customerRepo.save(c);
    }

    public Customer update(String id,Customer customer) {
        Optional<Customer> byId = customerRepo.findById(id);
        if(byId.isPresent())
        {
            Customer customer1 = byId.get();
            customer1.setCity(customer.getCity());
            customer1.setId(id);
            customer1.setEmail(customer.getEmail());
            customer1.setName(customer.getName());
            return customerRepo.save(customer1);

        }
        else
        {
            return null;
        }
    }
}