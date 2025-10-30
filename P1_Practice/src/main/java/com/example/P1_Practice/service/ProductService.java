package com.example.P1_Practice.service;

import com.example.P1_Practice.model.Product;
import com.example.P1_Practice.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

    public String home() {
        return "Home!!";
    }

    public void oneTime() {
        ArrayList<Product> products = new ArrayList<>();
        Product p1 = new Product();
        p1.setId(1);
        p1.setName("Phone");
        p1.setQuantity(4);
        p1.setPrice(20000);
        p1.setDescription("It is used to communicate and learn new things.");
        Product p2 = new Product();
        p2.setId(2);
        p2.setName("Laptop");
        p2.setQuantity(3);
        p2.setPrice(75000);
        p2.setDescription("Portable computer for work, coding, and entertainment.");
        Product p3 = new Product();
        p3.setId(3);
        p3.setName("Headphones");
        p3.setQuantity(10);
        p3.setPrice(2500);
        p3.setDescription("Used for listening to music and calls privately.");
        Product p4 = new Product();
        p4.setId(4);
        p4.setName("Smartwatch");
        p4.setQuantity(5);
        p4.setPrice(10000);
        p4.setDescription("Tracks health and shows notifications on your wrist.");
        Product p5 = new Product();
        p5.setId(5);
        p5.setName("Tablet");
        p5.setQuantity(2);
        p5.setPrice(30000);
        p5.setDescription("Used for browsing, reading, and multimedia consumption.");
        products.add(p1);
        products.add(p2);
        products.add(p3);
        products.add(p4);
        products.add(p5);
        repo.saveAll(products);
    }

    public List<Product> getProducts() {
        return repo.findAll();
    }
}
