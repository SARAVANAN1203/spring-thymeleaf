package com.example.productcatalog.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.productcatalog.entity.Product;
import com.example.productcatalog.repository.ProductRepository;

@Service
public class ProductService {

	
	@Autowired
	private ProductRepository repository;
	
	public void saveProduct(Product product) {
		repository.save(product);
	}
	
	public List<Product>getAllProducts(){
		return repository.findAll();
	}
	
	public List<Product>getProductsByCatagory(String catagory){
		return repository.findByCatagory(catagory);
	}
	

}
