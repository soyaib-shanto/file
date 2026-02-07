package com.example.file.controller;

import com.example.file.entity.*;
import com.example.file.repository.*;
import com.example.file.service.FileService;
import org.springframework.core.io.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;

@RestController
@RequestMapping("/files")
public class FileController {

    private final FileService fileService;
    private final FileMetadataRepository fileRepo;
    private final UserRepository userRepo;
    private final FileAccessRepository accessRepo;

    public FileController(FileService fileService,
                          FileMetadataRepository fileRepo,
                          UserRepository userRepo,
                          FileAccessRepository accessRepo) {
        this.fileService = fileService;
        this.fileRepo = fileRepo;
        this.userRepo = userRepo;
        this.accessRepo = accessRepo;
    }

    @PostMapping("/upload")
    public String upload(@RequestParam MultipartFile file,
                         @RequestParam String email) throws Exception {
        User user = userRepo.findByEmail(email).orElseThrow();
        return fileService.upload(file, user).getDownloadToken();
    }

    @PostMapping("/share")
    public String share(@RequestParam String token,
                        @RequestParam String email) {
        FileMetadata file = fileRepo.findByDownloadToken(token).orElseThrow();
        User user = userRepo.findByEmail(email).orElseThrow();

        FileAccess access = new FileAccess();
        access.setFile(file);
        access.setUser(user);
        accessRepo.save(access);

        return "Access granted";
    }

    @GetMapping("/download/{token}")
    public ResponseEntity<Resource> download(@PathVariable String token,
                                             @RequestParam String email) throws Exception {

        User user = userRepo.findByEmail(email).orElseThrow();
        FileMetadata file = fileRepo.findByDownloadToken(token).orElseThrow();

        if (!fileService.canDownload(file, user)) {
            return ResponseEntity.status(403).build();
        }

        Resource resource = new UrlResource(Path.of(file.getFilePath()).toUri());
        return ResponseEntity.ok(resource);
    }
}
