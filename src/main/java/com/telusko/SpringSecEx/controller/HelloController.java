package com.telusko.SpringSecEx.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class HelloController {
	@GetMapping("/")
	public String greet(HttpServletRequest req)
	{
		return "Welcom to home page  "+ req.getSession().getId();
		
	}

}
