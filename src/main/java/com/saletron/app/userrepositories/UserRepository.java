package com.saletron.app.userrepositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.saletron.app.entities.User;

@Repository 
public interface UserRepository  extends JpaRepository<User, Integer>{
	   Optional<User> findByEmail(String email);
	    Optional<User> findByUsername(String username);
}
