package com.example.demo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.demo.dto.User;

@Mapper
public interface UserMapper {
	User selectPassword(@Param("username") String username,
            			@Param("password") String password);
}
