package com.expensetracker.expense_tracker.controller;

import com.expensetracker.expense_tracker.entity.User;
import com.expensetracker.expense_tracker.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody User user) {

        if (user.getUsername() == null ||
            user.getUsername().trim().isEmpty() ||
            user.getPassword() == null ||
            user.getPassword().isEmpty()) {

            return ResponseEntity
                    .badRequest()
                    .body("Username and password are required");
        }

        if (userRepository.existsByUsername(user.getUsername())) {

            return ResponseEntity
                    .badRequest()
                    .body("Username already exists");
        }

        user.setPassword(
                passwordEncoder.encode(user.getPassword())
        );

        User savedUser = userRepository.save(user);

        savedUser.setPassword(null);

        return ResponseEntity.ok(savedUser);
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(
            @RequestBody User user,
            HttpSession session) {

        if (user.getUsername() == null ||
            user.getPassword() == null) {

            return ResponseEntity
                    .badRequest()
                    .body("Username and password are required");
        }

        User existingUser =
                userRepository.findByUsername(user.getUsername())
                        .orElse(null);

        if (existingUser == null) {

            return ResponseEntity
                    .status(401)
                    .body("Invalid username or password");
        }

        boolean passwordMatches =
                passwordEncoder.matches(
                        user.getPassword(),
                        existingUser.getPassword()
                );

        if (!passwordMatches) {

            return ResponseEntity
                    .status(401)
                    .body("Invalid username or password");
        }

        // Store the logged-in user's ID in the session
        session.setAttribute("userId", existingUser.getId());

        return ResponseEntity.ok(
                "Login successful"
        );
    }
}