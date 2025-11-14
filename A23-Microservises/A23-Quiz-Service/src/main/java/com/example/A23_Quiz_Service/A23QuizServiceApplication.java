package com.example.A23_Quiz_Service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class A23QuizServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(A23QuizServiceApplication.class, args);
        System.out.println("Running...");
	}

}
