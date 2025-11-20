package com.example.dao;

import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.entity.Customer;

@Repository
public class CustomerDao {

	@Autowired
	SessionFactory factory;
	public boolean insertCustomer(Customer customer) {
		
		Session session = factory.openSession();
		session.save(customer);
		session.beginTransaction().commit();
		return true;
	
	}
	public List<Customer> getAllCustomer() {
		Session session = factory.openSession();
		Criteria criteria = session.createCriteria(Customer.class);
		List<Customer> data = criteria.list();
		
		return data;
		
	}
	public boolean updateCustomerById(int id, String name) {
		Session session = factory.openSession();
		Customer cust = session.get(Customer.class, id);
		cust.setName(name);
		session.saveOrUpdate(cust);
		session.beginTransaction().commit();
		return true;
		
	}

}
