package com.SpringBootDemo.service;

import com.SpringBootDemo.LaptopRepository;
import com.SpringBootDemo.Model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LaptopService {
    @Autowired
    LaptopRepository repo;
    public void addLaptop(Laptop lap){
        System.out.println("Laptop is Good");
        repo.save(lap);
    }

    public boolean isGood(Laptop lap){
        return true;
    }
}
