package com.cat.controller;

import java.util.List;

import org.apache.catalina.connector.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cat.model.Student;
import com.cat.service.StudentServiceImpl;

@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentServiceImpl impl;
	
	@PostMapping("/register")
	public ResponseEntity<Student> registerStudent(@RequestBody Student std){
		Student data = impl.registerStudent(std);
		return new ResponseEntity<Student>(data,HttpStatus.OK);
	}
	
	@GetMapping("std/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable  Integer id){
		Student stu = impl.getStudentById(id);
		return new ResponseEntity<Student>(stu,HttpStatus.OK);
	}
	
	@GetMapping("/std/all")
	public ResponseEntity<List<Student>> getAllStudents(){
		List<Student> allStd = impl.getAllStudents();
		return new ResponseEntity<List<Student>>(allStd,HttpStatus.OK);
	}
	
	@PutMapping("/std/update/{id}")
	public ResponseEntity<Student> updateStudent(
	        @PathVariable Integer id,
	        @RequestBody Student student) {

		student.setId(id);
	    Student updatedStudent = impl.updateStudent(student, id);
	    return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
	}
	
	@DeleteMapping("/std/del/{id}")
	public void deleteById(@PathVariable Integer id) {
		impl.deleteStudentById(id);
	}
	
	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody Student student) {

	    Student data = impl.login(student.getRollno(), student.getPassword());

	    if(data != null) {

	        return new ResponseEntity<>(data, HttpStatus.OK);

	    }

	    return new ResponseEntity<>("Invalid Login", HttpStatus.UNAUTHORIZED);

	}

}
