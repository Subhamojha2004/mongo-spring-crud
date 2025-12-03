package com.example.mongo_spring_final.controller;

import com.example.mongo_spring_final.entity.Customer;
import com.example.mongo_spring_final.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    @Autowired
    private CustomerService service;


    @GetMapping("/getall")
    public ResponseEntity<List<Customer>> getAll() {
        List<Customer> allCustomers = service.getAllCustomers();
        return new ResponseEntity<>(allCustomers, HttpStatus.OK);


    }

    @PostMapping("/save")
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        Customer customer1 = service.createCustomer(customer);
        return new ResponseEntity<>(customer1, HttpStatus.OK);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id,@RequestBody Customer customer)
    {
        Customer update = service.update(id, customer);
        if(update!=null)
        {
            return new ResponseEntity<>(update,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}