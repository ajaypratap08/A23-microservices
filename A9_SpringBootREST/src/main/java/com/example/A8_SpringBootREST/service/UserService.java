package com.example.A8_SpringBootREST.service;


import com.example.A8_SpringBootREST.model.User;
import com.example.A8_SpringBootREST.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
    public User saveUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        System.out.println(user.getPassword());
        return userRepo.save(user);
    }

    public List<User> getAll() {
        return userRepo.findAll();
    }
}
