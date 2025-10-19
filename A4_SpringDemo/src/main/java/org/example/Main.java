package org.example;

import org.example.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.example.Alien; // ✅ Make sure to import the correct package

public class Main {
    public static void main(String[] args) {

            ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
            Alien obj = (Alien) context.getBean(Alien.class);
            obj.code();

//        Desktop dt = context.getBean("desktop", Desktop.class);
        Desktop dt = context.getBean( Desktop.class);
            dt.compile();









//        // ✅ Step 1: Load Spring configuration file from classpath (resources)
//        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
//
//        // ✅ Step 2: Retrieve the bean (ID must match spring.xml)
//        Alien obj = (Alien) context.getBean("alien1");
//
//        // ✅ Step 3: Test method
//        obj.code();
    }
}
