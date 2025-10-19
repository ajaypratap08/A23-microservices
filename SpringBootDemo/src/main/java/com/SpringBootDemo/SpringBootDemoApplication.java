package com.SpringBootDemo;

import com.SpringBootDemo.Model.Laptop;
import com.SpringBootDemo.service.LaptopService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringBootDemoApplication {

    public static void main(String[] args) {
        // Start the Spring Boot application and load the context
        ApplicationContext context = SpringApplication.run(SpringBootDemoApplication.class, args);
        System.out.println("Hello World");
        LaptopService service = context.getBean(LaptopService.class);
        Laptop lap = context.getBean(Laptop.class);
        service.addLaptop(lap);
    }
}
