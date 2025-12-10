package com.prudelyuk.arizona.services;

import com.prudelyuk.arizona.dto.UserWithTaskDTO;
import com.prudelyuk.arizona.enteties.User;
import com.prudelyuk.arizona.mapper.UserMapper;
import com.prudelyuk.arizona.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

import java.util.Optional;

import com.prudelyuk.arizona.enteties.Task;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserMapper userMapper;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepository.findById(id);
    }

    public UserWithTaskDTO getUserWithTask(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return userMapper.userToUserWithTaskDTO(user);
    }

    public List<UserWithTaskDTO> getAllUsersWithTasks() {
        List<User> users = userRepository.findAll();
        return users.stream()
                .map(userMapper::userToUserWithTaskDTO)
                .toList();
    }
}

