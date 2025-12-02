package com.smart;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.smart.Entities.User;

public interface Repository extends CrudRepository<User, Integer>{
	
	
	@Query("select u from User u where email = :email")
	public User getUserByUserName(@Param("email") String email);
	

}
