package com.example.travel.controllers;

import com.example.travel.dao.DivisionRepository;
import com.example.travel.entities.Customer;
import com.example.travel.entities.Division;
import org.springframework.data.rest.webmvc.RepositoryRestController;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RepositoryRestController
@CrossOrigin("http://localhost:4200")
public class CustomerController {

    private final DivisionRepository divisionRepository;
    private final com.example.travel.dao.CustomerRepository customerRepository;

    public CustomerController(DivisionRepository divisionRepository,
                              com.example.travel.dao.CustomerRepository customerRepository) {
        this.divisionRepository = divisionRepository;
        this.customerRepository = customerRepository;
    }

    @PostMapping("/customers")
    public ResponseEntity<?> createCustomer(@RequestBody Customer customer) {
        if (customer.getDivision() != null && customer.getDivision().getId() != null) {
            Division division = divisionRepository.findById(customer.getDivision().getId())
                    .orElseThrow(() -> new RuntimeException("Division not found"));
            customer.setDivision(division);
        }

        Customer savedCustomer = customerRepository.save(customer);
        return ResponseEntity.ok(savedCustomer);
    }
}