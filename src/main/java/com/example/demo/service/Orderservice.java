package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.modal.Demomodal;
import com.example.demo.modal.Ordermodal;
import com.example.demo.repo.Demorepo;
import com.example.demo.repo.Orderrepo;

@Service
public class Orderservice {

	@Autowired
	private Orderrepo orderrepo;
	
	@Autowired
	private Demorepo demorepo;
	
	public Ordermodal insert(Ordermodal ordermodal, int customerId) {
		Demomodal customer = demorepo.findById(customerId).orElseThrow(() -> new RuntimeException("Customer not found"));
		ordermodal.setCustomer(customer);
		return orderrepo.save(ordermodal);
	}  
	
	public Ordermodal update(int id, Ordermodal ordermodal) {
		Ordermodal existing = orderrepo.findById(id).orElse(null);
		if(existing != null) {
			existing.setProductname(ordermodal.getProductname());
			existing.setProductprice(ordermodal.getProductprice());
			return orderrepo.save(existing);
		}
		return null;
	}
	
	public void delete(int id) {
		orderrepo.deleteById(id);
	}
	
	public Ordermodal singlerecord(int id) {
		return orderrepo.findById(id).orElse(null);
	}
	
	public List<Ordermodal> fetchall(){
		List<Ordermodal> list = new ArrayList<>();
		orderrepo.findAll().forEach(list::add);
		return list;
	}
	
}
