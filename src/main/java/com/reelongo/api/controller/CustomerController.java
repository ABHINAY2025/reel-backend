package com.reelongo.api.controller;

import com.reelongo.api.model.Customer;
import com.reelongo.api.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
@CrossOrigin("*")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping("/save")
    public ResponseEntity<?> saveCustomer(@RequestBody Customer customer) {

        if (customer.getEmail() == null || customer.getEmail().isEmpty()) {
            return ResponseEntity.badRequest().body("Email is required");
        }

        String result = customerService.saveCustomer(customer);

        if (result == null) {
            return ResponseEntity.status(500).body("Failed to save profile");
        }

        return ResponseEntity.ok("Profile saved successfully");
    }

}
