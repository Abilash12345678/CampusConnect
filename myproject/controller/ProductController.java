package com.myproject.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.myproject.dto.ProductDTO;
import com.myproject.model.Product;
import com.myproject.service.ProductServices;
import com.myproject.util.ResponseUtil;


@RestController
public class ProductController {
	@Autowired
	private ProductServices productServices;

	@PostMapping("/save")
	public Map<String, Object> saveProduct(@RequestBody ProductDTO productDto) {
		Product product = productServices.saveProduct(productDto);
		if(product!=null) {
		return ResponseUtil.frameResponse("Product added Successfully", HttpStatus.OK);}
	return ResponseUtil.frameResponse("Failed", HttpStatus.BAD_REQUEST);
	}

	@GetMapping("/get")
	public Map<String, Object> getProduct() {
		return ResponseUtil.frameResponse("Product added Successfully", HttpStatus.OK,productServices.getAllProducts());

}
}
