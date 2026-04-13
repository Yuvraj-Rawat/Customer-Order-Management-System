package com.example.demo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.modal.Demomodal;
import com.example.demo.repo.Demorepo;

@Service
public class Demoservice {

	@Autowired
	private Demorepo demorepo;
	
	// Insert
	public Demomodal insert(Demomodal demomodal) {
		
//		return demorepo.save(demomodal);
		
		if(demomodal.getOrders()!=null) {
			demomodal.getOrders().forEach(order ->{
				order.setCustomer(demomodal);
			});
		}
		return demorepo.save(demomodal);
	}
	
	// Update
	public Demomodal update(int id, Demomodal demomodal) {
	    Demomodal existing = demorepo.findById(id).orElseThrow(()->new RuntimeException("Customer not found"));

	    if (existing != null) {
	        existing.setCname(demomodal.getCname()); // example field
	        existing.setCaddress(demomodal.getCaddress());
	        existing.setCphone(demomodal.getCphone());
	        return demorepo.save(existing);
	    }
	    return null;
	}
//	public Demomodal update(Demomodal demomodal) {
//		return demorepo.save(demomodal);
//	}
	
	// Delete
//	public String delete(int id) {
//	    if (demorepo.existsById(id)) {
//	        demorepo.deleteById(id);
//	        return "Deleted";
//	    }
//	    return "Record not found";
//	}
	public void delete(int id) {
		demorepo.deleteById(id);
	}
	
	// Single Fetch
	public Demomodal singlerecord(int id) {
		return demorepo.findById(id).orElse(null);
	}
	
	// All Fetch
	public List<Demomodal> fetchall(){
		List<Demomodal> list = new ArrayList<>();
		demorepo.findAll().forEach(list::add);
		return list;
//		return (List<Demomodal>)demorepo.findAll();
	}
	
	
}
