package com.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("student")
public class StudentController {

	@GetMapping("/show")
	public Student getStudent() {
		Student s1= new Student(101,"vp",1109.20f);
		return s1;
	}
	
}
