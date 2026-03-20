package com.codingsaint.tutorial.microservices.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.codingsaint.tutorial.microservices.model.User;

public interface UserRepository extends JpaRepository<User, Long>{
	

}
