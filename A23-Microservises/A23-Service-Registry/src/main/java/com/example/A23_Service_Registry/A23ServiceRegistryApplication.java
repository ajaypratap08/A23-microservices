package com.example.A23_Service_Registry;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class A23ServiceRegistryApplication {

	public static void main(String[] args) {
		SpringApplication.run(A23ServiceRegistryApplication.class, args);
        System.out.println("Running...");
	}

}
