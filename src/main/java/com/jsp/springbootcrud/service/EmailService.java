package com.jsp.springbootcrud.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	
	
	 @Autowired
	    MailSender mailSender;

	    public void sendEmail(String subject, String body) {

	        SimpleMailMessage message = new SimpleMailMessage();

	        message.setTo("chetanhp1207@gmail.com");
	        message.setSubject(subject);
	        message.setText(body);

	        mailSender.send(message);
}}
