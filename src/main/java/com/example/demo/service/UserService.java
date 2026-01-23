package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.User;
import com.example.demo.mapper.UserMapper;

@Service
public class UserService {
	
	private final UserMapper userMapper;
	
	public UserService(UserMapper userMapper) {
        this.userMapper = userMapper;
    }
	
	public User getUsers(String username,String password) {
        return userMapper.selectPassword(username,password);
    }
}
