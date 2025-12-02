package com.smart.controller;

import java.security.Principal;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.smart.Repository;
import com.smart.Entities.User;
import com.smart.emailservices.EmailServices;

import ch.qos.logback.core.joran.spi.NoAutoStart;


 
@Controller
public class ForgotPassword {
	 
	private String randomOTP = "";
	 
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;
	@Autowired
	private Repository userRepository ;
	// Email Entering page 
	@GetMapping("/forgot")
	public String forgot() {
		return "forgot";
	}
	
	// OTP Entering Page 
	@PostMapping("/sendOTP")
	public String forgotprocess(@RequestParam("email") String email) {
		System.out.println(email);
	
		 Random otp =new Random();
		 int OTP = otp.nextInt(900000) + 100000; // always between 100000–999999
		 randomOTP = String.valueOf(OTP);

		EmailServices mail =new EmailServices();
		
		String from = "alorealo143@gmail.com";
		String to = email;
		String message = "This is your verification Code please do not share it with any one !! "+  OTP;
		String subject = " Forgot Password Verification mail   " ;
		mail.sendEmail(to, from, subject, message);
		 
		return"sendOTP";
	}
	
	// Verification Page 
	@RequestMapping("/verify")
	public String verifyOTP(@RequestParam("OTP") String OTP,Model model) {
		String msg ="";
		
		if (randomOTP != null && randomOTP.equals(OTP)) {
		    return "newPassPage";
		}else {
			msg = "invalid verification Code !!";
			model.addAttribute("msg",msg);
			return "sendOTP";
		}
		 
	}
	
	@RequestMapping("/verificationDone")
	public String verificationDone(@RequestParam("username") String username,@RequestParam("newPassword") String pass,Model model) {
 
	String error ="";
	User user = userRepository.getUserByUserName(username);
	if(user==null) {
		error = "Invalid username  ";
		model.addAttribute("error",error);
		return "newPassPage";
	}else {
		user.setPassword(bCryptPasswordEncoder.encode(pass));
		userRepository.save(user);
		return"login";
	}
}
	
	
	
	
	
	
}


