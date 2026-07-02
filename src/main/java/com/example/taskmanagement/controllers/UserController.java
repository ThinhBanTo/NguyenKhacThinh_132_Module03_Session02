package com.example.taskmanagement.controllers;

import com.example.taskmanagement.models.Task;
import com.example.taskmanagement.models.User;
import com.example.taskmanagement.repositories.impl.UserRepository;
import com.example.taskmanagement.services.IUserService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static org.springframework.http.HttpStatus.CREATED;

@RestController
@RequestMapping("users")
@AllArgsConstructor

public class UserController {
    private final IUserService userService;

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers(@RequestParam(required = false) String search) {
        List<User> users=userService.findAllUsers();
        if (search!=null) {
            users=users.stream().filter(u->u.getUsername().toLowerCase().contains(search.toLowerCase())).toList();
        }
        return ResponseEntity.ok(users);   //200ok
    }
    @GetMapping("{id}")
    public ResponseEntity<User> getUserById(@PathVariable Integer id) {
        User user=userService.findUserById(id);
        return user != null ? ResponseEntity.ok(userService.findUserById(id)): ResponseEntity.notFound().build();
    //200ok/notfound
    }
    @PostMapping
    public ResponseEntity<User> createUser(@RequestBody User user) {
        return ResponseEntity.status(CREATED).body(userService.createUser(user));   //201
    }
    @PatchMapping("{id}")
    public ResponseEntity<User> updateUser(@PathVariable Integer id, @RequestBody User user) {
        User user1=userService.findUserById(id);
        if (user1==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(userService.updateUser(id, user));
        //200ok/notfound
    }
    @DeleteMapping("{id}")
    public ResponseEntity<User> deleteUser(@PathVariable Integer id) {
        User user=userService.findUserById(id);
        if (user==null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(userService.deleteUserById(id));
        //200ok/notfound
    }
}
