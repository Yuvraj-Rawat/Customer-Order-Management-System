package com.example.demo.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.modal.Ordermodal;

@Repository
public interface Orderrepo extends CrudRepository<Ordermodal, Integer> {

	
	
}
