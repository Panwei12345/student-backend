package com.example.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class UserController {
		
	 private final UserService userService;

	    public UserController(UserService userService) {
	        this.userService = userService;
	    }
	    
	    @PostMapping("/user")
	    public boolean getUsers(
	        @RequestBody User user)
	    {
	    	User user2 = userService.getUsers(user.getUsername(),user.getPassword());
	    	if (user2 == null) {
	            return false;
	        }
			return true;
	    }
}
