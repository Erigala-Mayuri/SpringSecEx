package com.telusko.SpringSecEx.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.telusko.SpringSecEx.model.Student;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class StudentController {
	private List<Student> students=new ArrayList<Student>(List.of(
			new Student(1,"Mayuri", 90),
			new Student(2,"Subbu",86)
			));
	
	@GetMapping("/students")
	public List<Student> getAllStudents()
	{
		return students;
		
		
	}
	@GetMapping("/csrf-token")
	public CsrfToken getCsrfToken(HttpServletRequest request)
	{
		return (CsrfToken) request.getAttribute("_csrf");
		
	}
	
	@PostMapping("/add")
	public Student addStudent(@RequestBody Student student)
	{
		 students.add(student);
		 return student;
	}

}
