package com.myproject.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.myproject.dto.ProductDTO;
import com.myproject.model.Product;
import com.myproject.repository.ProductRepository;
@Service
public class ProductServicesImpl implements ProductServices{
	@Autowired
	    private ProductRepository productRepository;
		@Override
		public Product saveProduct(ProductDTO ProductDTO) {
			// TODO Auto-generated method stub
			Product product=new Product();
			product.setProductname(ProductDTO.getProductName());
			product.setPorductId(ProductDTO.getProductId());
			product.setProductPrice(ProductDTO.getProductPrice());
			try{
				Product savedProduct=productRepository.save(product);
				return savedProduct;
			}catch(Exception e){
				return null;
			}
//			}
//			return productRepository.save(product);
		}

		@Override
		public List<Product> getAllProducts() {
			return productRepository.findAll();
		}		

}
