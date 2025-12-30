package com.example.fileupload;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main Spring Boot Application class for File Upload functionality.
 *
 * This application demonstrates:
 * - Single file upload using Thymeleaf forms
 * - Multiple file upload using AJAX/jQuery
 * - File storage management
 * - Exception handling for file operations
 */
@SpringBootApplication
public class FileUploadApplication {

    public static void main(String[] args) {
        SpringApplication.run(FileUploadApplication.class, args);
    }
}
