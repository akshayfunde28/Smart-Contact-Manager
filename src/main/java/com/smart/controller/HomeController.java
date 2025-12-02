package com.smart.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.smart.Repository;
import com.smart.Entities.User;
import jakarta.validation.Valid;



@Controller
public class HomeController {
	@Autowired
	Repository userRepo ;
	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder ;
	
	@RequestMapping("/")
	public String home(Model model ) {
		 
		return "home";
		
	}
	@GetMapping("/signin")
	public String homeeee() {
		System.out.println("working");
		return "login";
	}
	
	@RequestMapping("/about")
	public String about() {
		return "about";
		
	}
	@RequestMapping("/signup")
	public String signup(Model model) {
		model.addAttribute("user",new User());
		return "signUp";
		
	}
	
	@PostMapping("/do_resister")
	public String registerUser(@Valid @ModelAttribute("user") User user,BindingResult result1,
			@RequestParam(value ="agreement" ,defaultValue = "false") boolean agreement,Model model) {
		
		try {
		if(!agreement){
			throw new Exception("you have not agree the terms and conditions ");
		}
		if(result1.hasErrors()) {
			model.addAttribute("user",user);
			return "signUp";
		}
		user.setRole("ROLE_USER");
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		user.setEnabled(true);
		User result = userRepo.save(user);
		model.addAttribute("user",result);
		model.addAttribute("result" ,"1");
		return "signUp";
		
	}catch (Exception e) {
			e.printStackTrace();
			model.addAttribute("user",user);
			model.addAttribute("result" ,"0");
			model.addAttribute("msg",e.getMessage());
			return "signUp";

		}
		
	}
	
}
