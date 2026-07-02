package com.example.taskmanagement.repositories.impl;

import com.example.taskmanagement.models.Role;
import com.example.taskmanagement.models.User;
import com.example.taskmanagement.repositories.IUserRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository implements IUserRepository {
    public List<User> users;
    public UserRepository() {
        users = new ArrayList<>(
                List.of(
                new User(1,"user1","user1@gmail.com", Role.USER),
                new User(2,"user1","user1@gmail.com", Role.USER),
                new User(3,"user1","user1@gmail.com", Role.ADMIN)
                )
        );
    }
    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public  User addUser(User user) {
        users.add(user);
        return user;
    }

    @Override
    public User findById(Integer id) {
        return users.stream().filter(u -> u.getId().equals(id)).findFirst().orElse(null);
    }

    @Override
    public User save(Integer id, User user) {
        User user1 = findById(id);
        if (user1!=null){
            user1.setEmail(user.getEmail());
            user1.setUsername(user.getUsername());
            user1.setRole(user.getRole());
            return user1;
        }
        return null;
    }

    @Override
    public User deleteById(Integer id) {
        User user = findById(id);
        if (user!=null){
            users.remove(user);
            return user;
        }
        return null;
    }
}
