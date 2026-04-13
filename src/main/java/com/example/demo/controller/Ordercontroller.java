package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.modal.Ordermodal;
import com.example.demo.service.Orderservice;

@RestController
@RequestMapping("/orders")
public class Ordercontroller {

	@Autowired
	private Orderservice orderservice;
		
		@PostMapping("/insert/{id}")
		public Ordermodal insert(@RequestBody Ordermodal ordermodal, @PathVariable int id) {
			return orderservice.insert(ordermodal, id);
		}
		
		@PutMapping("/update/{id}")
		public Ordermodal update(@PathVariable int id, @RequestBody Ordermodal ordermodal) {
			return orderservice.update(id, ordermodal);
		}
		
		@DeleteMapping("/delete/{id}")
		public String delete(@PathVariable int id) {
			orderservice.delete(id);
			return "Order remove";
		}
		
		@GetMapping("/single/{id}")
		public Ordermodal singlerecord(@PathVariable int id) {
			return orderservice.singlerecord(id);
		}
		
		@GetMapping("/alldata")
		public List<Ordermodal> fetchall(){
			return orderservice.fetchall();
		}
	
		
		
//		 {
//		        "cname": "Shub",
//		        "caddress": "Tokyo",
//		        "cphone": "123456789",
//		        "orders": [
//		            {
//		                "productname":"Samsung s24 Ultra",
//		                "productprice":"₹1,12,000"
//		            }
//		        ]
//		    }
}
