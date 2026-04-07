package com.example.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.Student;
import com.example.demo.service.StudentService;
import com.example.demo.util.JwtUtil;

@RestController
@RequestMapping("/api")
public class StudentController {

	    private final StudentService studentService;

	    public StudentController(StudentService studentService) {
	        this.studentService = studentService;
	    }
	    
//	    @PostMapping("/refresh")
//	    public Map<String, String> refresh(@RequestBody Map<String, String> body) {
//	        String refreshToken = body.get("refreshToken");
//
//	        try {
//	            String username = JwtUtil.parseToken(refreshToken);
//
//	            String newAccessToken = JwtUtil.generateAccessToken(username);
//
//	            return Map.of("accessToken", newAccessToken);
//	        } catch (Exception e) {
//	            throw new RuntimeException("refresh token invalid");
//	        }
//	    }
	    
		@GetMapping("/students")
	    public List<Student> getAllStudents(
	    		@RequestParam(required = false) String name,
	    		@RequestParam(required = false) String gender
	    		) {
	        return studentService.getAllStudents(name,gender);
	    }
		
		@PostMapping("/students")
	    public void addStudent(@RequestBody Student student) {
	        studentService.addStudent(student);
	    }
		
		@DeleteMapping("/students/{id}")
		public void deleteStudentById(@PathVariable Long id) {
		    studentService.deleteStudent(id);
		}
		
		@PutMapping("/students/{id}")
		public void updateStudent(
		        @PathVariable Long id,
		        @RequestBody Student updatedStudent) {
			updatedStudent.setId(id);
		    studentService.updateStudent(updatedStudent);
		}
}
