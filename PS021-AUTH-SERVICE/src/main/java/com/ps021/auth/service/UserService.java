package com.ps021.auth.service;

import org.springframework.stereotype.Service;

import com.ps021.auth.entity.User;
import com.ps021.auth.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User signup(User user) {

        if (user.getRole() == null || user.getRole().isEmpty()) {
            user.setRole("STUDENT");
        }

        return repository.save(user);
    }

    public User login(String username, String password) {

        User user = repository.findByUsername(username).orElse(null);

        if (user != null && user.getPassword().equals(password)) {
            return user;
        }

        return null;
    }
}
