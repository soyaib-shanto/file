package com.example.file.entity;

import jakarta.persistence.*;

@Entity
public class FileAccess {

    @Id
    @GeneratedValue
    private Long id;

    @ManyToOne
    private FileMetadata file;

    @ManyToOne
    private User user;

    public void setFile(FileMetadata file) { this.file = file; }
    public void setUser(User user) { this.user = user; }
}
