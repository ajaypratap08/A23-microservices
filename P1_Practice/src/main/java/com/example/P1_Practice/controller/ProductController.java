package com.example.P1_Practice.controller;

import com.example.P1_Practice.model.Product;
import com.example.P1_Practice.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ProductController {
    @Autowired
    ProductService service;
    @GetMapping(path = "/home")
    public String home(){
        return service.home();
    }
    @GetMapping(path = "oneTime")
    public void oneTime(){
        service.oneTime();
    }
    @GetMapping(path = "getProduct" ,produces = {"application/json"})
    @ResponseBody
    public List<Product> getProducts(){
        return service.getProducts();
    }



}
