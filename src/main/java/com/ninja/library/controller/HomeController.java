package com.ninja.library.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@GetMapping("/")
	public Map<String, String> home() {
		Map<String, String> response = new HashMap<>();
		response.put("message", "Welcome to the Library Management API !"); 
		return response;
	}
}
