package com.jsp.springbootcrud.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jsp.springbootcrud.entity.Department;

public interface DepartmentRepo extends JpaRepository<Department, Integer>{
	Optional<Department> findByDnameIgnoreCase(String dname);

}
