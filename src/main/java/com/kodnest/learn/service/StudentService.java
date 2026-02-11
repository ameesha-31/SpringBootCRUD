package com.kodnest.learn.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.kodnest.learn.entity.Student;
import com.kodnest.learn.repository.StudentRepository;

@Service
public class StudentService {
	StudentRepository studRepo;
	public StudentService(StudentRepository studRepo) {
		this.studRepo = studRepo;
	}
	
	public void createStudent(Student st) {
		studRepo.save(st);
	}
	
	public Optional<Student> getStudent(int roll) {
	    return studRepo.findById(roll);
	}

	
    public List<Student> getAllStudent() {
		List<Student> studlist = studRepo.findAll();
		return studlist;
	}
    public void updateStudent(Student st) {
		studRepo.save(st);
	}
    
    public void deleteStudent(int roll) {
		studRepo.deleteById(roll);
	}
    

	public Student getStudentbyEmail(String email) {
		Student st = studRepo.findByEmail(email);
		return st;
	}
	
}
