package com.docker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docker.entity.User;
import com.docker.service.UserService;

@RestController
@RequestMapping("/user/")
public class UserController {
	
	@Autowired
	UserService uservice;

	@GetMapping("allusers")
	public ResponseEntity<List<?>>findall()
	{
		List<User>allusers=uservice.allUsers();
		return ResponseEntity.ok(allusers);
	}
	
	@PostMapping("adduser")
	public ResponseEntity<String>addUser(@RequestBody User user)
	{
		uservice.addUser(user);
		return ResponseEntity.ok("User saved");
	}
}
