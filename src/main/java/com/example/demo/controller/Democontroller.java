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

import com.example.demo.modal.Demomodal;
import com.example.demo.service.Demoservice;

@RestController
@RequestMapping("/customer")
public class Democontroller {

	@Autowired
	private Demoservice demoservice;

	// routes

	@PostMapping("/insert")
	public Demomodal insert(@RequestBody Demomodal demomodal) {
		return demoservice.insert(demomodal);
	}

	@PutMapping("/update/{id}")
	public Demomodal update(@PathVariable int id, @RequestBody Demomodal demomodal) {
		return demoservice.update(id,demomodal);
	}

	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		demoservice.delete(id);
		return "Data Deleted";
	}

	@GetMapping("/single/{id}")
	public Demomodal singlerecord(@PathVariable int id) {
		return demoservice.singlerecord(id);
	}

	@GetMapping("/alldata")
	public List<Demomodal> fetchall() {
		return demoservice.fetchall();
	}

}
