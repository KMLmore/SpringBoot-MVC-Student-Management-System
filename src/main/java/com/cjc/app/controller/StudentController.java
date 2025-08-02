package com.cjc.app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.cjc.app.constants.UserCredentials;
import com.cjc.app.model.Student;
import com.cjc.app.service.StudentService;

@Controller
public class StudentController {
	@Autowired
	private StudentService StudentService;

	@RequestMapping(value = "/")
	public String handleLandingRequest() {
		return "index";
	}

	@RequestMapping(value = "/reg")
	public String handleRegRequest() {
		return "register";
	}

	@RequestMapping(value = "/register")
	public String handleRegisterMappping(@ModelAttribute Student student) {
		System.out.println("In controller layer..." + student);
		StudentService.saveStudent(student);
		return "index";
	}
	
	@RequestMapping(value="/log")
	public String handleLogRequest()
	{
		return "login";
	}

	@RequestMapping(value = "/login")
	public String handleLoginMapping(@RequestParam String username, @RequestParam String password, Model model)
	{
		System.out.println("usrname: "+username);
		System.out.println("password: "+password);
		
		// validate username and password
		if(username.equalsIgnoreCase(UserCredentials.USERNAME) && password.equals(UserCredentials.PASSWORD))
		{
			List<Student> list = StudentService.getStudents();
			model.addAttribute("data", list);
			return "success";
			
		}
		return "index";
	}
}
