package com.kodnest.learn.controller;


import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.kodnest.learn.entity.Student;
import com.kodnest.learn.service.StudentService;

@RestController
public class StudentController {
    StudentService studService;
    
    public StudentController(StudentService studService) {
    	this.studService = studService;
    }
    @PostMapping("/create")
    public String create(@RequestBody Student st) {
    	studService.createStudent(st);
    	return "Student is saved.";
    }
    @GetMapping("/get/{roll}")
    public Student get(@PathVariable int roll) {
        return studService.getStudent(roll).orElse(null);
    }

    @GetMapping("/getAll")
    public List<Student> getAll() {
    	return studService.getAllStudent();
    }
    @GetMapping("/update/{roll}")
    public String update(@PathVariable int roll, @RequestBody Student st) {
    	st.setRoll(roll);
    	studService.updateStudent(st);
    	return "Student is updated";
    }
    @GetMapping("/delete/{roll}")
    public String delete(@PathVariable int roll) {
    	studService.deleteStudent(roll);
    	return "Student is deleted";
    }
    
    @GetMapping("/getemail/{email}")
    public Student getStudentbyEmail(@PathVariable String email) {
    	return studService.getStudentbyEmail(email);
    }
    
}
