package com.jsp.springbootcrud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springbootcrud.entity.Department;
import com.jsp.springbootcrud.repository.DepartmentRepo;

@Service
public class DepartmentService {
	@Autowired
	DepartmentRepo departmentRepo;
	
	public Department saveDepartment(Department d) {
		return departmentRepo.save(d);
		
		
	}
}
