package com.example.file.controller;

import com.example.file.config.JwtUtil;
import com.example.file.entity.User;
import com.example.file.repository.UserRepository;
import com.example.file.service.UserService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final UserRepository userRepo;
    private final JwtUtil jwtUtil;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public AuthController(UserService userService,
                          UserRepository userRepo,
                          JwtUtil jwtUtil) {
        this.userService = userService;
        this.userRepo = userRepo;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping("/register")
    public String register(@RequestParam String email,
                           @RequestParam String password) {
        userService.register(email, password);
        return "Check email for verification link";
    }

    @GetMapping("/verify")
    public String verify(@RequestParam String token) {
        userService.verify(token);
        return "Account verified";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password) {

        User user = userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.isVerified())
            throw new RuntimeException("Email not verified");

        if (!encoder.matches(password, user.getPassword()))
            throw new RuntimeException("Invalid credentials");

        return jwtUtil.generateToken(email);
    }
}
