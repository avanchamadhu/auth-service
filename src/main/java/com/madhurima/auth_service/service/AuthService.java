package com.madhurima.auth_service.service;

import com.madhurima.auth_service.entity.User;
import com.madhurima.auth_service.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository repo;

    public String login(String username, String password) {

        return repo.findByUsername(username)
                .filter(user -> user.getPassword().equals(password))
                .map(user -> "Login Success")
                .orElse("Invalid Credentials");
    }
}