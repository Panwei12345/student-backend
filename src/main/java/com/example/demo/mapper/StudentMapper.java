package com.example.demo.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import com.example.demo.dto.Student;

@Mapper
public interface StudentMapper {
	int selectAllCount();
	
	List<Student> selectAll(
			@Param("name") String name,
			@Param("gender") String gender
			);
	
	int insertStudent(Student student); 
	
	int deleteStudent(Long id); 
	
	int updateStudent(Student student); 
}
