package com.splitledger.splitledger.service;

import org.springframework.stereotype.Service;
import com.splitledger.splitledger.entity.User;

import com.splitledger.splitledger.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(User user) {
        return repository.save(user);
    }
}
