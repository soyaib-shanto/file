package com.example.file.service;

import com.example.file.entity.*;
import com.example.file.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.UUID;

@Service
public class FileService {

    private final FileMetadataRepository fileRepo;
    private final FileAccessRepository accessRepo;

    public FileService(FileMetadataRepository fileRepo, FileAccessRepository accessRepo) {
        this.fileRepo = fileRepo;
        this.accessRepo = accessRepo;
    }

    public FileMetadata upload(MultipartFile file, User user) throws Exception {
        String token = UUID.randomUUID().toString();

        Files.createDirectories(Path.of("uploads"));

        Path path = Path.of("uploads/" + token);
        Files.copy(file.getInputStream(), path);

        FileMetadata meta = new FileMetadata();
        meta.setFileName(file.getOriginalFilename());
        meta.setFilePath(path.toString());
        meta.setDownloadToken(token);
        meta.setOwner(user);

        return fileRepo.save(meta);
    }

    public boolean canDownload(FileMetadata file, User user) {
        return accessRepo.existsByFileAndUser(file, user);
    }
}
