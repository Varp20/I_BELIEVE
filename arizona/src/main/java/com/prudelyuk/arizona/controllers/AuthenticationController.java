package com.prudelyuk.arizona.controllers;

import com.prudelyuk.arizona.dto.LoginRequest;
import com.prudelyuk.arizona.dto.SignupRequest;
import com.prudelyuk.arizona.dto.UserWithTaskDTO;

import com.prudelyuk.arizona.enteties.User;
import com.prudelyuk.arizona.repositories.UserRepository;
import com.prudelyuk.arizona.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.prudelyuk.arizona.services.UserService;

import java.util.Optional;


@RestController
@RequestMapping("/api/v1/auth")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final JwtUtil jwtUtils;

    @Autowired
    public AuthenticationController(AuthenticationManager authenticationManager,
                                    UserRepository userRepository,
                                    PasswordEncoder encoder,
                                    JwtUtil jwtUtils) {
        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.encoder = encoder;
        this.jwtUtils = jwtUtils;
    }

    @Autowired
    private UserService userService;

    @PostMapping("/signin")
    public ResponseEntity<String> authenticateUser(@RequestBody LoginRequest request) {

        String login;
        if (request.getName() != null && !request.getName().isBlank()) {
            login = request.getName();
        } else if (request.getEmail() != null && !request.getEmail().isBlank()) {
            login = request.getEmail();
        } else {
            return ResponseEntity.badRequest().body("Name or email is required");
        }

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        login,
                        request.getPassword()
                )
        );

        UserDetails userDetails = (UserDetails) authentication.getPrincipal();
        String token = jwtUtils.generateToken(userDetails.getUsername());

        return ResponseEntity.ok(token);
    }

    @PostMapping("/signup")
    public ResponseEntity<String> registerUser(@RequestBody SignupRequest request) {

        if (userRepository.existsByName(request.getName())) {
            return ResponseEntity.badRequest().body("User with this name already exists");
        }

        if (userRepository.existsByEmail(request.getEmail())) {
            return ResponseEntity.badRequest().body("User with this email can be here");
        }

        User newUser = new User();
        newUser.setName(request.getName());
        newUser.setEmail(request.getEmail());
        newUser.setAvatar(request.getAvatar());
        newUser.setCompleted(false);
        newUser.setPassword(encoder.encode(request.getPassword()));

        userRepository.save(newUser);

        return ResponseEntity.ok("User registered successfully!");
    }

    @GetMapping("/me")
    public ResponseEntity<User> getMe(Authentication authentication) {
        String username = authentication.getName();
        Optional<User> optUser = userRepository.findByEmail(username);
        if (optUser.isEmpty()) {
            optUser = userRepository.findByName(username);
        }

        if (optUser.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(optUser.get());
    }
}