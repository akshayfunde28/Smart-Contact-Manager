package com.smart;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.smart.Entities.Contact;

public interface contactRepo extends JpaRepository<Contact, Integer> {

	@Query("from Contact c where  c.user.id =:userId")
	//pageable ke pass current page and  per page ka data hoga 
	public Page<Contact> findContactByusetId(@Param("userId") int  userId,Pageable page);
	
	
}
