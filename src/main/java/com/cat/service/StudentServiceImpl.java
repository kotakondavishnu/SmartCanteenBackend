package com.cat.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cat.model.Student;
import com.cat.repo.StudentRepo;
@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private StudentRepo repo;

	@Override
	public Student registerStudent(Student std) {
		
		return repo.save(std);
	}

	@Override
	public List<Student> getAllStudents() {
		
		return repo.findAll();
	}

	@Override
	public Student saveStudent(Student s) {
		
		return repo.save(s);
	}

	@Override
	public Student getStudentById(Integer id) {
		Student val = repo.findById(id).get();

		return val;
	}

	@Override
	public Student updateStudent(Student student,Integer id) {

	    Optional<Student> existingStudent = repo.findById(student.getId());

	    if (existingStudent.isPresent()) {
	        return repo.save(student);
	    }

	    throw new RuntimeException("Student not found with id: " + student.getId());
	}
	

	@Override
	public void deleteStudentById(Integer id) {
		 Optional<Student> val = repo.findById(id);
		if(val.isPresent()) {
			repo.deleteById(id);
		}
		
	}

	public Student login(String rollno, String password) {


	    Student student = repo.findByRollno(rollno);


	    if(student != null && student.getPassword().equals(password)) {

	        return student;

	    }


	    return null;

	}
	
	
}
