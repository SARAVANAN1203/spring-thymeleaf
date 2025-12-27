package com.example.productcatalog.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.productcatalog.entity.Product;
import com.example.productcatalog.service.ProductService;
import org.springframework.ui.Model;


@Controller
public class ProductController {
	
	@Autowired
	private ProductService service;
	
	@GetMapping("/")
	public String home() {
		return "index";
	}

	@GetMapping("/addProduct")
	public String addProductForm(Model model) {
		model.addAttribute("product", new Product());
		return "add-product";
	}
	
	@PostMapping("/saveProduct")
	public String saveProduct(@ModelAttribute Product product) {
		service.saveProduct(product);
		return "redirect:/displayProducts";
	}
	
	@GetMapping("/displayProducts")
	public String displayProducts(Model model) {
		model.addAttribute("Products", service.getAllProducts());
		return "display-products";
	}
}
