package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Customer;
import com.example.service.CustomerService;

@RestController
public class CustomerController {
	
	@Autowired
	CustomerService service;
	
	@PostMapping("insertcustomer")
	public String insertCustomer(@RequestBody Customer customer) {
	return service.insertCustomer(customer);
		
	}
	
	@GetMapping("all")
	List<Customer> getAllCustomer(){
		
		return service.getAllCustomer();
	}
	
	@PutMapping("updatecustomer/{id}/{name}")
	String updateCustomerById(@PathVariable int id,@PathVariable String name) {
		return service.updateCustomerById(id,name);
		
	}
}
