package com.spring.customer.service;

import java.util.List;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.customer.model.Customer;
import com.spring.customer.repository.CustomerRepository;

@Service
public class CustomerService {
	
	@Autowired
	private CustomerRepository customerRepository;
	
	public List<Customer> getCustomers() {
		return customerRepository.findAll();
	}
	
	public Optional<Customer> getCustomerById(int id) {
		return customerRepository.findById(id);
	}
	
	public Customer createCustomer(Customer customer) {
		return customerRepository.save(customer);
	}
	

	public Customer updateCustomer(int id, Customer updatedCustomer) {
	        return customerRepository.findById(id).map(customer -> {
	            customer.setTitle(updatedCustomer.getTitle());
	            customer.setCustomerName(updatedCustomer.getCustomerName());
	            customer.setEmail(updatedCustomer.getEmail());
	            customer.setMobileNumber(updatedCustomer.getMobileNumber());
	            customer.setPassword(updatedCustomer.getPassword());
	            return customerRepository.save(customer);
	        }).orElse(null);
	    }
	
	public void deleteCustomerById(int customerId) {
		customerRepository.deleteById(customerId);
	}
	
	public Optional<Customer> loginCustomer(String email, String password) {
        return customerRepository.findByEmailAndPassword(email, password);
    }
	
	public Optional<Customer> getCustomerByEmail(String email) {
		return customerRepository.findCustomerByEmail(email);
	}
}