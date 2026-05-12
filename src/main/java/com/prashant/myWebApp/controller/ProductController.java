package com.prashant.myWebApp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.prashant.myWebApp.model.Product;
import com.prashant.myWebApp.service.ProductService;

@RestController
public class ProductController {

	@Autowired
	private ProductService service;

	@RequestMapping("/products")
	public List<Product> getProducts() {
		return service.getProducts();
	}

}
