package com.cat.service;

import java.util.List;

import com.cat.model.Student;

public interface StudentService {

	public Student registerStudent(Student std);
	public List<Student> getAllStudents();
	public Student saveStudent(Student s);
	public Student getStudentById(Integer id);
	public Student updateStudent(Student s,Integer id);
	public void deleteStudentById(Integer id);
	
	
}
