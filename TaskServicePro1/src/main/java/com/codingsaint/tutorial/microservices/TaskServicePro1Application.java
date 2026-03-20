package com.codingsaint.tutorial.microservices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class TaskServicePro1Application {

	public static void main(String[] args) {
		SpringApplication.run(TaskServicePro1Application.class, args);
	}

}
