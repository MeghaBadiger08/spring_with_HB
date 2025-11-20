package com.example.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.dao.CustomerDao;
import com.example.entity.Customer;

@Service
public class CustomerService {
	
	@Autowired
	CustomerDao dao;

	public String insertCustomer(Customer customer) {
		boolean isInserted = dao.insertCustomer(customer);
		
		if (isInserted) {
			return "Employee inserted successfully..!!";
		} else {
            return "Not inserted..!!";
		}
		
	}

	public List<Customer> getAllCustomer() {
		List<Customer> data = dao.getAllCustomer();
		
		if (data != null) {
			return data;
		}else {
			return null;
		}
		
	}

	public String updateCustomerById(int id, String name) {
		boolean isUpdated = dao.updateCustomerById(id,name);
		
		if (isUpdated) {
			return "Customer Updated successfully...!!";
		} else {
            return "Updation failed..!!";
		}
	}
	
	

	 
}
