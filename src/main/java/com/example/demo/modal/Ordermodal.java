package com.example.demo.modal;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="orders")
public class Ordermodal {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int oid;
	@Column
	private String productname;
	@Column
	private String productprice;
	
	@ManyToOne
	@JoinColumn(name = "cust_id", nullable = false)
	@JsonIgnoreProperties({"orders"})
	private Demomodal customer;
		
	
	@Override
	public String toString() {
		return "Ordermodal [oid=" + oid + ", productname=" + productname + ", productprice=" + productprice + "]";
	}
	
	public Demomodal getCustomer() {
		return customer;
	}
	public void setCustomer(Demomodal customer) {
		this.customer = customer;
	}
	public int getOid() {
		return oid;
	}
	public void setOid(int oid) {
		this.oid = oid;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public String getProductprice() {
		return productprice;
	}
	public void setProductprice(String productprice) {
		this.productprice = productprice;
	}
	
}
