package com.example.A14_Spring_Security_demo.dap;

import com.example.A14_Spring_Security_demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
        User findByUsername(String username);
}
