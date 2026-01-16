package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.dto.Student;
import com.example.demo.mapper.StudentMapper;

@Service
public class StudentService {
	
	private final StudentMapper studentMapper;

    public StudentService(StudentMapper studentMapper) {
        this.studentMapper = studentMapper;
    }

    public List<Student> getAllStudents(String name,String gender) {
        return studentMapper.selectAll(name,gender);
    }
    
    public void addStudent(Student student) {
        studentMapper.insertStudent(student);
    }
    
    public void deleteStudent(Long id) {
        studentMapper.deleteStudent(id);
    }
    
    public void updateStudent(Student student) {
        studentMapper.updateStudent(student);
    }
}
