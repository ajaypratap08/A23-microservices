package com.example.A14_Spring_Security_demo.service;

import com.example.A14_Spring_Security_demo.dap.UserRepo;
import com.example.A14_Spring_Security_demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    UserRepo userRepo;
    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public User saveUser(User user){
        user.setPassword(encoder.encode(user.getPassword()));
        System.out.println(user.getPassword());
        return userRepo.save(user);
    }

    public List<User> getAll() {
        return userRepo.findAll();
    }
}
