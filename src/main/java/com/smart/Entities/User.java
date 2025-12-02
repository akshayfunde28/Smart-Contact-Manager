package com.smart.Entities;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.type.TrueFalseConverter;
import org.springframework.stereotype.Controller;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name="User")
public class User {
	
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private int id ;
	@Column(unique = true)
	@NotBlank(message="Email is required !!!")
	private String email ;
	@NotBlank(message="Name is required !!!")
	@Size(min=2 ,max = 20 ,message="Name should be minimum 2 and maximum 20 character")
	private String name ;
	private String role ;
	@Size(min = 6,message="Password Should be minimum 6 character, use special character in it.")
	private String password ;
	private String imageUrl ;
	@Column(length = 500)
	private String about ;
	private boolean enabled ;
	@OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
	private List<Contact> contacts = new ArrayList<>();
	
	
	public User() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public User(int id, String email, String name, String role, String password, String imageUrl, String about,
			boolean enabled, List<Contact> contacts) {
		super();
		this.id = id;
		this.email = email;
		this.name = name;
		this.role = role;
		this.password = password;
		this.imageUrl = imageUrl;
		this.about = about;
		this.enabled = enabled;
		this.contacts = contacts;
	}

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getImageUrl() {
		return imageUrl;
	}
	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}
	public String getAbout() {
		return about;
	}
	public void setAbout(String about) {
		this.about = about;
	}
	public boolean isEnabled() {
		return enabled;
	}
	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}
	
	public List<Contact> getContacts() {
		return contacts;
	}
	public void setContacts(List<Contact> contacts) {
		this.contacts = contacts;
	}
	@Override
	public String toString() {
		return "User [id=" + id + ", email=" + email + ", name=" + name + ", role=" + role + ", password=" + password
				+ ", imageUrl=" + imageUrl + ", about=" + about + ", enabled=" + enabled + "]";
	}
	
	
	
	


}
