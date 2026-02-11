package com.kodnest.learn.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.kodnest.learn.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

		Student findByEmail(String email);
}
