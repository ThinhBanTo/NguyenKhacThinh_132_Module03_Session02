package com.example.taskmanagement.services;

import com.example.taskmanagement.models.User;

import java.util.List;

public interface IUserService {
    public List<User> findAllUsers();
    public User findUserById(Integer id);
    public User createUser(User user);
    public User updateUser(Integer id,User user);
    public User deleteUserById(Integer id);
}
