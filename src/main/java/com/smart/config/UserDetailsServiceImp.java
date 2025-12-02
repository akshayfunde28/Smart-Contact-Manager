package com.smart.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import com.smart.Repository;
import com.smart.Entities.User;

public class UserDetailsServiceImp implements UserDetailsService {
	
	@Autowired
	private Repository UserRepo ;
	

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		User user = UserRepo.getUserByUserName(username);
		
		if(user == null) {
			throw new UsernameNotFoundException(" Register First !!! ");
		}
		CustomUserDetails customUserDetails = new CustomUserDetails(user);
		
		
		
		return customUserDetails;
	}

}
