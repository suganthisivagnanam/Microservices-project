package com.codingsaint.tutorial.microservices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class EurekaServerPro1Application {

	public static void main(String[] args) {
		SpringApplication.run(EurekaServerPro1Application.class, args);
	}

}
