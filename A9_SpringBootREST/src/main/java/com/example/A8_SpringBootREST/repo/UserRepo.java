package com.example.A8_SpringBootREST.repo;

import com.example.A8_SpringBootREST.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepo extends JpaRepository<User,Integer> {
        User findByUsername(String username);
}
