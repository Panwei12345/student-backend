package com.example.demo;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.example.demo.dto.Student;
import com.example.demo.mapper.StudentMapper;

@SpringBootTest
class StudentSystemdemoApplicationTests {
	
	@Autowired
	private StudentMapper studentMapper;
	
	@Test
	void contextLoads() {
	}

	@Test
	void testStudent() {
		int result = studentMapper.selectAllCount();
		System.out.println("MyBatisテスト結果: " + result);
	}
	
}
