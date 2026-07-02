package com.example.taskmanagement.services.impl;

import com.example.taskmanagement.models.User;
import com.example.taskmanagement.repositories.impl.UserRepository;
import com.example.taskmanagement.services.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {
    private final UserRepository userRepository;
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    public User findUserById(Integer id) {
        return userRepository.findById(id);
    }
    public User createUser(User user) {
        return userRepository.addUser(user);
    }
    public User updateUser(Integer id, User user) {
        return userRepository.save(id, user);
    }
    public User deleteUserById(Integer id) {
        return userRepository.deleteById(id);
    }
}
