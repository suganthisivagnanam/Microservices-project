package com.codingsaint.tutorial.microservices.model;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="UserServicePro1")
public interface UserClient {

@GetMapping("/users")
public List<User> getUser();
}
