package com.codegnan.app.springjavawebapp05.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomePageController {
	@GetMapping({"/", "/home"})
	public String getHomePage() {
		String viewName = "home-page";
		
		return viewName;
	}
}