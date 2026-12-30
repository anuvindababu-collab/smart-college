package com.smartcollege.smart_college.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.smartcollege.smart_college.service.UserService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {

    private final UserService userService;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserService userService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        return userService.findByEmail(request.email())
                .map(user -> {

                    // Checks the typed password against the stored hash
                    boolean matches = passwordEncoder.matches(
                            request.password(),
                            user.getPassword()
                    );

                    if (!matches) {
                        return ResponseEntity
                                .badRequest()
                                .body("Invalid email or password");
                    }

                    Map<String, Object> response = new HashMap<>();
                    response.put("message", "Login successful");
                    response.put("userId", user.getUserId());
                    response.put("name", user.getName());
                    response.put("email", user.getEmail());
                    response.put("role", user.getRole().name());

                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> ResponseEntity
                        .badRequest()
                        .body("Invalid email or password"));
    }

    public record LoginRequest(String email, String password) {
    }
}