package com.example.file.service;

import com.example.file.entity.*;
import com.example.file.repository.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final VerificationTokenRepository tokenRepo;
    private final EmailService emailService;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository userRepo,
                       VerificationTokenRepository tokenRepo,
                       EmailService emailService) {
        this.userRepo = userRepo;
        this.tokenRepo = tokenRepo;
        this.emailService = emailService;
    }

    public void register(String email, String password) {
        User user = new User();
        user.setEmail(email);
        user.setPassword(encoder.encode(password));
        user.setVerified(false);
        userRepo.save(user);

        VerificationToken token = new VerificationToken();
        token.setToken(UUID.randomUUID().toString());
        token.setExpiry(LocalDateTime.now().plusMinutes(10));
        token.setUser(user);
        tokenRepo.save(token);

        emailService.sendVerification(email, token.getToken());
    }

    public void verify(String tokenStr) {
        VerificationToken token = tokenRepo.findByToken(tokenStr)
                .orElseThrow(() -> new RuntimeException("Invalid token"));

        if (token.getExpiry().isBefore(LocalDateTime.now()))
            throw new RuntimeException("Token expired");

        User user = token.getUser();
        user.setVerified(true);
        userRepo.save(user);
    }
}
