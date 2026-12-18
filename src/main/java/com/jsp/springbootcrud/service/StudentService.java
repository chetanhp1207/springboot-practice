
package com.jsp.springbootcrud.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springbootcrud.entity.Department;
import com.jsp.springbootcrud.entity.Student;
import com.jsp.springbootcrud.exception.StudentNotFound;
import com.jsp.springbootcrud.repository.DepartmentRepo;
import com.jsp.springbootcrud.repository.StudentRepo;
import com.jsp.springbootcrud.util.OtpGenerator;

@Service
public class StudentService {

    @Autowired
    StudentRepo repo;

    @Autowired
    EmailService eservice;

    @Autowired
    OtpGenerator generator;
    
    
    @Autowired
    DepartmentRepo deRepo;

    // Save one student and send OTP
    public Student saveStudent(Student student, String dname) {

        if (repo.existsByEmail(student.getEmail())) {
            throw new RuntimeException("Student already exists");
        }

        Department department = deRepo.findByDnameIgnoreCase(dname)
                .orElseThrow(() -> new RuntimeException("Department not found"));

        student.setDepartment(department);
        // Assign department to student
        student.setDepartment(department);

        // Set bidirectional address relationship
        if (student.getAdress() != null) {
            student.getAdress().setStudent(student);
        }

        String otp = generator.generateOtp();
        System.out.println("OTP: " + otp);
        student.setOtp(otp);

        Student savedStudent = repo.save(student);

        // Send OTP email
        try {
            eservice.sendEmail(savedStudent.getEmail(), otp);
            System.out.println("OTP email sent successfully");
        } catch (Exception e) {
            System.out.println("Email sending failed: " + e.getMessage());
        }

        return savedStudent;
    }

    // Verify OTP
    public String verify(int id, String otp) {

        Student s = findStudentById(id);

        if ("Verified".equals(s.getOtp())) {
            return "Already verified";
        }

        if (s.getOtp() != null && s.getOtp().equals(otp)) {
            s.setOtp("Verified");
            repo.save(s);
            return "Verified successfully";
        }

        return "Invalid OTP";
    }

    // Save multiple students
    public List<Student> saveAllStudents(List<Student> students) {
        return repo.saveAll(students);
    }

    // Find all students
    public List<Student> findAllStudents() {
        return repo.findAll();
    }

    // Find student by ID
    public Student findStudentById(int id) {

        return repo.findById(id)
                .orElseThrow(() -> new StudentNotFound());
    }

    // Complete update (PUT)
    public Student update(int id, Student s) {

        Student existing = findStudentById(id);

        existing.setName(s.getName());
        existing.setAge(s.getAge());
        existing.setMarks(s.getMarks());
        existing.setEmail(s.getEmail());
        existing.setMobile(s.getMobile());
        existing.setPassword(s.getPassword());

        return repo.save(existing);
    }

    // Partial update (PATCH)
    public Student partialUpdate(int id, Student editedData) {

        Student existing = findStudentById(id);

        if (editedData.getName() != null) {
            existing.setName(editedData.getName());
        }

        if (editedData.getAge() != 0) {
            existing.setAge(editedData.getAge());
        }

        if (editedData.getMarks() != 0) {
            existing.setMarks(editedData.getMarks());
        }

        if (editedData.getEmail() != null) {
            existing.setEmail(editedData.getEmail());
        }

        if (editedData.getMobile() != null) {
            existing.setMobile(editedData.getMobile());
        }

        if (editedData.getPassword() != null) {
            existing.setPassword(editedData.getPassword());
        }

        return repo.save(existing);
    }

    // Delete by ID
    public void deleteById(int id) {

        Student s = findStudentById(id);
        repo.delete(s);
    }

    // Delete all
    public void deleteAll() {
        repo.deleteAll();
    }

    // Find by name
    public List<Student> findByName(String name) {
        return repo.findByName(name);
    }

    // Find marks between two values
    public List<Student> findByMarks(double min, double max) {
        return repo.findByMarksBetween(min, max);
    }

    // Find marks greater than given value
    public List<Student> findGreaterMarks(double max) {
        return repo.findByMarksGreaterThan(max);
    }

    // Check name exists
    public boolean existsByName(String name) {
        return repo.existsByName(name);
    }

    // Find by age
    public List<Student> findByAge(int age) {
        return repo.findByAge(age);
    }
}
