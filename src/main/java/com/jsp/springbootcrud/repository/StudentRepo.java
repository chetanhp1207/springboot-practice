package com.jsp.springbootcrud.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.jsp.springbootcrud.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {
	List<Student> findByName(String name);
	List<Student> findByMarksBetween(double min,double max);
	List<Student> findByMarksGreaterThan(double marks);
	boolean existsByName(String name);
	
	@Query("select s from Student s where s.age = :age")
	List<Student> findByAge(@Param("age") int age);
	
	boolean existsByEmail(String email);
}
