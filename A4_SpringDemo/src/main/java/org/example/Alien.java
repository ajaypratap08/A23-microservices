package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien {
    // ✅ Step 4: Declare dependencies
    private int age;
    // simple property
    private Computer com;   // dependency (interface)
    // ✅ Default constructor (used in property-based injection)
    public Alien() {
        System.out.println("Alien object created...");
    }
    // ✅ Parameterized constructor (used in constructor-based injection)
    public Alien(int age, Computer com) {
        System.out.println("Parameterized constructor called...");
        this.age = age;
        this.com = com;
    }
    // ✅ Setter methods (for property-based injection)
    public void setAge(int age) {
        this.age = age;
    }
@Autowired
@Qualifier("desktop")
    public void setCom(Computer com) {
        this.com = com;
    }
    // ✅ Business method
    public void code() {
        System.out.println("Age: " + age);
        System.out.println("Coding...");
        com.compile(); // Calls compile() method of the injected Computer
    }
}
