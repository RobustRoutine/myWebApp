package com.prashant.myWebApp.service;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import com.prashant.myWebApp.model.Product;

@Service
public class ProductService {

	private List<Product> products = Arrays.asList(new Product(101, "iPhone", 80000), new Product(102, "GoPro", 40000),
			new Product(103, "MacBook Air", 118000));

	public List<Product> getProducts() {
		return products;
	}

}
