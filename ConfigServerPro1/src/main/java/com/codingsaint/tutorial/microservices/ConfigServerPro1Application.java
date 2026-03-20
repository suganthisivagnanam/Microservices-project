package com.codingsaint.tutorial.microservices;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;

@SpringBootApplication
@EnableConfigServer
public class ConfigServerPro1Application {

	public static void main(String[] args) {
		SpringApplication.run(ConfigServerPro1Application.class, args);
	}

}
