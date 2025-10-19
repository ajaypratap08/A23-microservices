package org.example;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer {
    public Desktop(){
        System.out.println("Desktop Compiled");
    }
    @Override
    public void compile() {
        System.out.println("Compiling using Desktop...");
    }
}
