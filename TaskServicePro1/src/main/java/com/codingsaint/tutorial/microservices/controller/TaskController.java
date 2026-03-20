package com.codingsaint.tutorial.microservices.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.codingsaint.tutorial.microservices.model.User;
import com.codingsaint.tutorial.microservices.model.UserClient;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

@RestController
@RequestMapping("/tasks")
public class TaskController {
@Autowired
private UserClient userClient;
@GetMapping("/users")
@CircuitBreaker(name="userService",fallbackMethod="fallbackGetUser")
public List<User> getUser() 
{
	return userClient.getUser();
}

public List<User> fallbackGetUser(Throwable e)
{
	System.out.println("Fallback executed");
	return List.of(new User(0L,"User Service Down - fallbackResponse"));
}
}
