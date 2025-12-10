package com.prudelyuk.arizona.controllers;

import com.prudelyuk.arizona.dto.UserWithTaskDTO;
import com.prudelyuk.arizona.services.UserService;
import com.prudelyuk.arizona.enteties.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/user")
@CrossOrigin

public class UserController {
    @Autowired
    private UserService userService;

    @GetMapping("/allusers")
    public List<User> getAllUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/byid/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id).orElse(null);

    }

    @GetMapping("bydto/{user_id}")
    public UserWithTaskDTO getUserWithTask(@PathVariable Long user_id) {
        return userService.getUserWithTask(user_id);
    }

    @GetMapping("/allusers_with_tasks")
    public List<UserWithTaskDTO> getAllUsersWithTasks() {
        return userService.getAllUsersWithTasks();
    }
}
