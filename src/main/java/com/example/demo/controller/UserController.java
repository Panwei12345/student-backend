package com.example.demo.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.User;
import com.example.demo.service.UserService;
import com.example.demo.util.JwtUtil;

@RestController
@RequestMapping("/api")
public class UserController {
		
	 private final UserService userService;

	    public UserController(UserService userService) {
	        this.userService = userService;
	    }
	    
	    @PostMapping("/user")
	    public Map<String, String> getUsers(@RequestBody User user
//	    		,HttpSession session
	    		)
	    {
	    	User user2 = userService.getUsers(user.getUsername(),user.getPassword());
	    	if (user2 == null) {
	            return null;
	        }
	    	
//	    	session.setAttribute("user", user2);
	    	String accessToken = JwtUtil.generateAccessToken(user2.getUsername());
	        String refreshToken = JwtUtil.generateRefreshToken(user2.getUsername());

	        Map<String, String> result = new HashMap<>();
	        result.put("accessToken", accessToken);
	        result.put("refreshToken", refreshToken);

	        return result;
	    }
	    
//	    @PostMapping("/refresh")
//	    public Map<String, String> refresh(@RequestBody Map<String, String> body) {
//
//	        String refreshToken = body.get("refreshToken");
//
//	        try {
//	            String username = JwtUtil.parseToken(refreshToken);
//
//	            String newAccessToken = JwtUtil.generateAccessToken(username);
//
//	            Map<String, String> result = new HashMap<>();
//	            result.put("accessToken", newAccessToken);
//
//	            return result;
//
//	        } catch (Exception e) {
//	            throw new RuntimeException("refresh token invalid");
//	        }
//	    }
	    
//	    @GetMapping("/me")
//	    public String me(HttpServletRequest request) {
//	        return (String) request.getAttribute("username");
//	    }
}
