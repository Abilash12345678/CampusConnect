package com.myproject.service;

import java.util.List;

import com.myproject.dto.ProductDTO;
import com.myproject.model.Product;
public interface ProductServices {
	public Product saveProduct(ProductDTO productDTO);
	public List <Product> getAllProducts();

}