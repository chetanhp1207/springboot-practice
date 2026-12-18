package com.jsp.springbootcrud.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	JavaMailSender sender;
	
	
	
	public String sendEmail(String setTo,String otp) {
		
		SimpleMailMessage message=new SimpleMailMessage();
		message.setFrom("chetanhp1207@gmail.com");
		message.setTo(setTo);
		message.setSubject("otp sent succesfully");
		message.setText("Your Otp is: "+otp);
		sender.send(message);
		return "Mail sent successfully";
		
	}
	
	
}
