package com.prashant.myWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@RequestMapping("/")
	public String greet() {
		return "Welcome to Prashant's WebApp!!!";
	}

	@RequestMapping("/about")
	public String about() {
		return "This Project is to simply learn Spring Boot properly!!!";
	}

}
