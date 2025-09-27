package com.campushire.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.campushire.entity.Student;
import com.campushire.entity.User;
import com.campushire.model.LoginRequest;
import com.campushire.service.StudentServiceImpl;
import com.campushire.service.UserServiceImpl;

@RestController
@RequestMapping("/auth") // base url
public class AuthController {

	@Autowired
	private UserServiceImpl userServiceImpl;

	@Autowired
	private StudentServiceImpl studentServiceImpl;

	@PostMapping("/user-login")
	public User userLogin(@RequestBody LoginRequest loginRequest) {

		return userServiceImpl.authenticateUser(loginRequest);
	}

	@PostMapping("/student-login")
	public Student studentLogin(@RequestBody LoginRequest loginRequest) {

		return studentServiceImpl.authenticateStudent(loginRequest);
	}

}
