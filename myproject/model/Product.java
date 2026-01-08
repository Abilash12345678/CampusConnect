package com.myproject.model;

//import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
@Entity
public class Product {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long porductId;
//	@Column(name="name",unique=true)
	private String productname;
	private String productPrice;
	public Product() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Product(Long porductId, String productname, String productPrice) {
		super();
		this.porductId = porductId;
		this.productname = productname;
		this.productPrice = productPrice;
	}
	public Long getPorductId() {
		return porductId;
	}
	public void setPorductId(Long porductId) {
		this.porductId = porductId;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public String getProductPrice() {
		return productPrice;
	}
	public void setProductPrice(String productPrice) {
		this.productPrice = productPrice;
	}
	@Override
	public String toString() {
		return "Product [porductId=" + porductId + ", productname=" + productname + ", productPrice=" + productPrice
				+ "]";
	}
	
	
	

}
