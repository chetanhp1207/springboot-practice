
package com.jsp.springbootcrud.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.springbootcrud.entity.Department;
import com.jsp.springbootcrud.entity.Student;
import com.jsp.springbootcrud.repository.DepartmentRepo;
import com.jsp.springbootcrud.util.OtpGenerator;

@Service
public class DepartmentService {

    @Autowired
    DepartmentRepo departmentRepo;

    @Autowired
    EmailService eservice;

    @Autowired
    OtpGenerator generator;

    public Department saveDepartment(Department d) {

        for (Student s : d.getS()) {

            String generateotp = generator.generateOtp();

            s.setOtp(generateotp);
            s.setDepartment(d);

            eservice.sendEmail(
                "Your Student OTP",
                "Your OTP is: " + generateotp
            );
        }

        return departmentRepo.save(d);
    }
}
