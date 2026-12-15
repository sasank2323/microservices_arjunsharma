package com.service_discovry.service_eurekha;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ServiceEurekhaApplication {

	public static void main(String[] args) {
		SpringApplication.run(ServiceEurekhaApplication.class, args);
	}

}
