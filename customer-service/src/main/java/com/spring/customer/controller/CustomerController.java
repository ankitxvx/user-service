package com.spring.customer.controller;

import com.spring.customer.dto.LoginRequest;
import com.spring.customer.model.Customer;
import com.spring.customer.repository.CustomerRepository;
import com.spring.customer.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "http://localhost:4200")
public class CustomerController {

	@Autowired
    private CustomerService customerService;
	@Autowired
	CustomerRepository customerRepository;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // Get all customers
    @GetMapping
    public List<Customer> getAllCustomers() {
        return customerService.getCustomers();
    }

    // Get customer by ID
    @GetMapping("/{id}")
    public Optional<Customer> getCustomerById(@PathVariable int id) {
        return customerService.getCustomerById(id);
    }

    // Create a new customer
    @PostMapping("/register")
    public Customer createCustomer(@RequestBody Customer customer) {
        return customerService.createCustomer(customer);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable int id, @RequestBody Customer updatedCustomer) {
        Customer customer = customerService.updateCustomer(id, updatedCustomer);
        if (customer != null) {
            return ResponseEntity.ok(customer);
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    // Delete customer by ID
    @DeleteMapping("/{id}")
    public void deleteCustomer(@PathVariable int id) {
        customerService.deleteCustomerById(id);
    }
    
    @PostMapping("/login")
    public Optional<Customer> loginCustomer(@RequestBody LoginRequest loginRequest) {
    	System.out.println("Login attempt received");
        String email = loginRequest.getEmail();
        String password = loginRequest.getPassword();
        return customerService.loginCustomer(email, password);
    }
}