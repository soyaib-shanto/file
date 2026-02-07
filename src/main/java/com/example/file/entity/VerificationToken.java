package com.example.file.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class VerificationToken {

    @Id
    @GeneratedValue
    private Long id;

    private String token;
    private LocalDateTime expiry;

    @OneToOne
    private User user;

    public String getToken() { return token; }
    public LocalDateTime getExpiry() { return expiry; }
    public User getUser() { return user; }

    public void setToken(String token) { this.token = token; }
    public void setExpiry(LocalDateTime expiry) { this.expiry = expiry; }
    public void setUser(User user) { this.user = user; }
}
