package com.assignment.assignment.controller;

import com.assignment.assignment.model.User;
import com.assignment.assignment.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{id}")
    public User gerUserById(@PathVariable Integer id) {
        return userService.getUserById(id);
    }

    @PostMapping
    public User addNewUser(@RequestBody User user) {
        System.out.println("this is user" + user);
        return userService.addUser(user);
    }

    @DeleteMapping("/{id}")
    public void deleteUser(Integer id) {
        userService.deleteUser(id);
    }
}
