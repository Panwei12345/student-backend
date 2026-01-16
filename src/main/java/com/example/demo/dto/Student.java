package com.example.demo.dto;

public class Student {
	
	private Long id;
    private String studentNo;
    private String name;
    private String gender;
    private Integer age;
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getStudentNo() {
		return studentNo;
	}
	public void setStudentNo(String studentNo) {
		this.studentNo = studentNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public Integer getAge() {
		return age;
	}
	public void setAge(Integer age) {
		this.age = age;
	}
	@Override
	public String toString() {
		return "Stundent [id=" + id + ", studentNo=" + studentNo + ", name=" + name + ", gender=" + gender + ", age="
				+ age + "]";
	}
    
    
}
