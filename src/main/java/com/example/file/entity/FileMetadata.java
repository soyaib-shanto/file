package com.example.file.entity;

import jakarta.persistence.*;

@Entity
public class FileMetadata {

    @Id
    @GeneratedValue
    private Long id;

    private String fileName;
    private String filePath;

    @Column(unique = true)
    private String downloadToken;

    @ManyToOne
    private User owner;

    public String getFileName() { return fileName; }
    public String getFilePath() { return filePath; }
    public String getDownloadToken() { return downloadToken; }
    public User getOwner() { return owner; }

    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
    public void setDownloadToken(String downloadToken) { this.downloadToken = downloadToken; }
    public void setOwner(User owner) { this.owner = owner; }
}
