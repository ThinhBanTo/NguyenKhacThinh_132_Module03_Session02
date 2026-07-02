package com.example.taskmanagement.repositories;

import com.example.taskmanagement.models.User;

import java.util.List;

public interface IUserRepository {
    List<User> findAll();
    User addUser(User user);
    User findById(Integer id);
    User save(Integer id, User user);
    User deleteById(Integer id);
}
