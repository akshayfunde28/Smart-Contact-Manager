package com.smart.controller;

import java.awt.print.Pageable;
import java.beans.Encoder;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.security.Principal;
import java.util.List;
import com.smart.config.MyConfiguration;
import jakarta.servlet.http.HttpSession;
import org.apache.el.stream.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.smart.Repository;
import com.smart.contactRepo;
import com.smart.Entities.Contact;
import com.smart.Entities.User;
import com.smart.Msg_helper.Message;

@Controller
@RequestMapping("/user")
public class UserController {

    private final UserDetailsService getUserDetailsService;

    private final MyConfiguration myConfiguration;
	@Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;
	@Autowired
	private Repository userRepository ;
	@Autowired
	private contactRepo  contactrepo ;
	// constructor
    UserController(MyConfiguration myConfiguration, UserDetailsService getUserDetailsService) {
        this.myConfiguration = myConfiguration;
        this.getUserDetailsService = getUserDetailsService;
    }
	
	
	@ModelAttribute
	public void addcommandata (Model model ,Principal principal) {
		String userName = principal.getName();
	   User user = userRepository.getUserByUserName(userName);
	   model.addAttribute("user",user);
	}
	
	
@RequestMapping("/userDash")
	public String user_Controller( Model model,Principal principal) {
		return "normal/user_Dashboard";  
	}

	@GetMapping("/addcontact")
		public String addcontact(Model model) {
		model.addAttribute("contact",new Contact());
		return "normal/addcontact";
	}
	
	@PostMapping("/process-contact")
	public String processForm(@ModelAttribute Contact contact,Principal principal, 
			@RequestParam("Uploadimage") MultipartFile file,Model model,HttpSession session) {
	      		String name =principal.getName();
	      		try {
	      				User user=	userRepository.getUserByUserName(name);
	      			if(file.isEmpty()) {
	      				contact.setImage("contacts.png");
	      			}else {      				
	      			   File path = 	 new ClassPathResource("/static/images").getFile();
	      			   Path path2 = Paths.get(path.getAbsolutePath()+ "/"+file.getOriginalFilename());
	      			 Files.copy(file.getInputStream(), path2, StandardCopyOption.REPLACE_EXISTING);
	      		    contact.setImage(file.getOriginalFilename());
	      			}
	      			contact.setUser(user);
	      		 user.getContacts( ).add(contact);
		System.out.println(contact.getName());
		// Contact Save 
		userRepository.save(user);
			session.setAttribute("msg",new Message("Contact added successfully ","sucess"));
			//			model.addAttribute("msg"," Contact Added Successfully !!!");
	      		}catch(Exception e ) {
	      			System.out.println("Error "+ e.getMessage());
	      			if(e.getMessage() != null) {
	      				session.setAttribute("msg",new Message(" something wents wrong  !!!","danger"));
	      					      			 model.addAttribute("error"," something wents wrong  !!!");
	      					      			return "redirect:/user/addcontact";
	      			}
	      		}
		return "normal/addcontact";
	}
	
@GetMapping("/showContact/{page}")
public String showContact(@PathVariable("page") Integer page,Model model,Principal principal) {
	String name = principal.getName();
	   User user =userRepository.getUserByUserName(name);
	 int userId =   user.getId();
	  PageRequest pageable = PageRequest.of(page, 5);
	    Page<Contact> conList = this.contactrepo.findContactByusetId(userId,pageable);
	    model.addAttribute("contacts", conList);
	    model.addAttribute("currentPage" ,page);
	    model.addAttribute("totalpages",conList.getTotalPages());
	return "normal/showContact";
}

@RequestMapping("/contact/{cid}")
public String showContactDetails(@PathVariable("cid") Integer conID,Model model,Principal principal) {
			String user = principal.getName();
		User  userData=userRepository.getUserByUserName(user);
Contact  showContact =contactrepo.getById(conID);
if(userData.getId()==showContact.getUser().getId())
model.addAttribute("Con_Detail",showContact);		
return "normal/Con_Detail";
}


@GetMapping("/delete/{id}")
public String deleteContact(@PathVariable("id") Integer cid) {
	this.contactrepo.deleteById(cid);
	return "redirect:/user/showContact/0";
}


@GetMapping("/update/{id}")
public String updateContact(@PathVariable("id") Integer cid,@ModelAttribute("contact") Contact contact ,Model model) { 
	Contact conUpdate	= this.contactrepo.getById(cid);
	model.addAttribute("conUpdate",conUpdate);
	return "normal/updateContact";
}


@PostMapping("/updateFinalData")
public String updateFinalData(@ModelAttribute Contact contact, @RequestParam("cid") Integer cidUpdate,Principal principal,HttpSession session,
		@RequestParam("Uploadimage") MultipartFile file,Model model) {	
	
try {
 String userName =	principal.getName();
 			User user =this.userRepository.getUserByUserName(userName);
 			contact.setUser(user);
 			 Contact  oldContactDetails=this.contactrepo.getById(cidUpdate);			
	if(file.isEmpty()) {
		contact.setImage(oldContactDetails.getImage());	
		}else {	
			//deleting old file
			   File Oldpath = 	 new ClassPathResource("/static/images").getFile();
			   File file2 = new File(Oldpath,oldContactDetails.getImage() );
			
			//saving new file
		   File path = 	 new ClassPathResource("/static/images").getFile();
		   Path path2 = Paths.get(path.getAbsolutePath()+ "/"+file.getOriginalFilename());
		 Files.copy(file.getInputStream(), path2, StandardCopyOption.REPLACE_EXISTING);
	    contact.setImage(file.getOriginalFilename());
		}
	model.addAttribute("msg","Contact Updated ");
	contact.setCid(cidUpdate);
	this.contactrepo.save(contact);
	System.out.println(this.contactrepo.save(contact));  
	session.setAttribute("msg",new Message("Contact Updated  successfully ","sucess"));
}catch (Exception e) {
		session.setAttribute("msg",new Message(" something wents wrong  !!!","danger"));
	System.out.println(e.getMessage());
	return "redirect:/user/update/" + cidUpdate;
}
	return "redirect:/user/contact/"+cidUpdate;
}


@RequestMapping("/showProfile")
public String showProfile(Model model) {
	
	
return "normal/showProfile";	
}
@RequestMapping("/changePass")
public String changePass(Model model) {
return "normal/changePassword";	
}

@PostMapping("/change-password")
public String changePass(Model model,
        @RequestParam("currentPassword") String currentPassword,
        @RequestParam("newPassword") String newPassword,
        @RequestParam("confirmPassword") String confirmPassword,
        Principal principal) {

    String username = principal.getName();
    User userData = userRepository.getUserByUserName(username);

    boolean flag = false;
    String successMessage = null;
    String errorMessage = null;

    // Validate current password
    if (!bCryptPasswordEncoder.matches(currentPassword, userData.getPassword())) {
        flag = true;
        errorMessage = "Current password is incorrect!";
    } else if (!newPassword.equals(confirmPassword)) {
        flag = true;
        errorMessage = "New password and Confirm password do not match!";
    } else {
        userData.setPassword(bCryptPasswordEncoder.encode(newPassword));
        userRepository.save(userData);
        flag = false;
        successMessage = "Password changed successfully!";
    }

    model.addAttribute("flag", flag);
    model.addAttribute("successMessage", successMessage);
    model.addAttribute("errorMessage", errorMessage);

    return "normal/changePassword"; // Return to the same changePassword page to show messages
}


@PostMapping("/create_order")
@ResponseBody
public String  payment() {
	System.out.println(" payment is starting ....");
	return "Done !!!";
}



}










