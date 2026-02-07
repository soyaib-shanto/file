package com.example.file.repository;

import com.example.file.entity.FileAccess;
import com.example.file.entity.FileMetadata;
import com.example.file.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileAccessRepository extends JpaRepository<FileAccess, Long> {
    boolean existsByFileAndUser(FileMetadata file, User user);
}
