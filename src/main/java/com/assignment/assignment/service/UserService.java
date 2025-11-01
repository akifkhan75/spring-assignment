package com.assignment.assignment.service;

import com.assignment.assignment.model.User;

import java.util.List;

public interface UserService {

    public List<User> getAllUsers();
    public User getUserById(Integer id);
    public User addUser(User user);
    public User updateUser(User user);
    public void deleteUser(Integer id);

}
