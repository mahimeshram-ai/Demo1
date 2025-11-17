package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.demo.entity.Employee;
import com.example.demo.service.EmployeeService;

@Controller
public class EmployeeController {

	@Autowired
	EmployeeService service;
	
	@GetMapping("home")
	public String homePage() {

		return "home";
	}

	@GetMapping("register")
	public String register() {

		return "register";
	}
	
	
	 @PostMapping("/employee/register")
	    public String submitForm(
	            @RequestParam int eId,
	            @RequestParam String name,
	            @RequestParam String email,
	            @RequestParam String address,
	            Model model) {

		 Employee e1= new Employee();
		          e1.seteId(eId);
		          e1.setName(name);
		          e1.setEmail(email);
		          e1.setAddress(address);
		 
		 service.saveEmployee(e1);
	     
	        return "register";
	    }
	

	@GetMapping("/test")
	public String hello(Model model) {
		
	Employee e=	service.getEmployee(1);
		
		
		model.addAttribute("name","Employee name ="+ e.getName() );
		model.addAttribute("address","Employee address ="+ e.getAddress());
		model.addAttribute("email","Employee email ="+ e.getEmail());
		model.addAttribute("id","Employee id ="+ e.geteId());
		return "hello"; // this will load hello.html from templates folder
	}
}
