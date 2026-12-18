
package com.jsp.springbootcrud.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.springbootcrud.entity.Student;
import com.jsp.springbootcrud.service.StudentService;

import jakarta.validation.Valid;

@RestController
public class StudentController {

    @Autowired
    StudentService service;

    @GetMapping("/")
    public String home() {
        return "Spring Boot CRUD API is running";
    }

    // Save one student
    @PostMapping("/save/{dname}")
    public Student save(@PathVariable String dname,@Valid @RequestBody Student s) {
        return service.saveStudent(s, dname);
    }

    // Save multiple students
    @PostMapping("/saveall")
    public List<Student> saveAll(
            @RequestBody List<@Valid Student> s) {
        return service.saveAllStudents(s);
    }

    // Find all
    @GetMapping("/findall")
    public List<Student> findAll() {
        return service.findAllStudents();
    }

    // Find by ID
    @GetMapping("/find/{id}")
    public Student findById(@PathVariable int id) {
        return service.findStudentById(id);
    }

    // Complete update
    @PutMapping("/update/{id}")
    public Student update(
            @PathVariable int id,
            @Valid @RequestBody Student s) {
        return service.update(id, s);
    }

    // Partial update
    @PatchMapping("/partial/{id}")
    public Student updatePartially(
            @PathVariable int id,
            @RequestBody Student s) {
        return service.partialUpdate(id, s);
    }

    // Delete by ID
    @DeleteMapping("/delete/{id}")
    public String deleteById(@PathVariable int id) {
        service.deleteById(id);
        return "Student deleted successfully";
    }

    // Delete all
    @DeleteMapping("/deleteall")
    public String deleteAll() {
        service.deleteAll();
        return "All records deleted";
    }

    // Find by name
    @GetMapping("/findbyname/{name}")
    public List<Student> findByName(@PathVariable String name) {
        return service.findByName(name);
    }

    // Find marks greater than
    @GetMapping("/findgreat/{max}")
    public List<Student> findGreaterMarks(@PathVariable double max) {
        return service.findGreaterMarks(max);
    }

    // Find marks between
    @GetMapping("/greater/{min}/{max}")
    public List<Student> findByMarks(
            @PathVariable double min,
            @PathVariable double max) {
        return service.findByMarks(min, max);
    }

    // Check name exists
    @GetMapping("/exist/{name}")
    public boolean existsByName(@PathVariable String name) {
        return service.existsByName(name);
    }

    // Find by age
    @GetMapping("/findage/{age}")
    public List<Student> findByAge(@PathVariable int age) {
        return service.findByAge(age);
    }

    // Verify OTP
    @GetMapping("/verify/{id}/{otp}")
    public String verify(
            @PathVariable int id,
            @PathVariable String otp) {
        return service.verify(id, otp);
    }
}
