package com.prudelyuk.arizona.controllers;

import com.prudelyuk.arizona.dto.UserWithTaskDTO;
import com.prudelyuk.arizona.enteties.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.prudelyuk.arizona.repositories.UserRepository;
import com.prudelyuk.arizona.services.UserService;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1")
public class MainController {

    @Autowired
    UserRepository userRepository;

    @Autowired
    UserService userService;

    @GetMapping("/welcome")
    public String allAccess() {
        return "everyone access";
    }

    @GetMapping("/user")
    public String userAccess() {
        return "User content with jwt";
    }

    @GetMapping("/me-with-tasks")
    public ResponseEntity<UserWithTaskDTO> getMyUserWithTasks(Authentication authentication) {
        String username = authentication.getName();

        Optional<User> optUser = userRepository.findByEmail(username);

        if (optUser.isEmpty()) {
            optUser = userRepository.findByName(username);
        }

        if (optUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        User user = optUser.get();
        UserWithTaskDTO dto = userService.getUserWithTask(user.getId());

        return ResponseEntity.ok(dto);
    }
}