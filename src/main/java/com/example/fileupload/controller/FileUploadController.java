package com.example.fileupload.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Controller handling file upload operations.
 *
 * Supports:
 * - Single file upload via form submission
 * - Multiple file upload via AJAX
 */
@Controller
public class FileUploadController {

    // Upload folder path - change this to your desired location
    private static final String UPLOAD_FOLDER = "uploads/";

    /**
     * Display the single file upload page.
     */
    @GetMapping("/")
    public String index() {
        return "upload";
    }

    /**
     * Display the single file upload page.
     */
    @GetMapping("/upload")
    public String showUploadPage() {
        return "upload";
    }

    /**
     * Handle single file upload via form submission.
     *
     * @param file The uploaded file
     * @param redirectAttributes For flash messages
     * @return Redirect to upload status page
     */
    @PostMapping("/upload")
    public String uploadFile(@RequestParam("file") MultipartFile file,
                             RedirectAttributes redirectAttributes) throws IOException {

        // Check if file is empty
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("message", "Please upload a file with data");
            return "redirect:/upload-status";
        }

        // Create upload directory if it doesn't exist
        Path uploadPath = Paths.get(UPLOAD_FOLDER);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // Get file bytes and write to destination
        byte[] bytes = file.getBytes();
        Path path = Paths.get(UPLOAD_FOLDER + file.getOriginalFilename());
        Files.write(path, bytes);

        redirectAttributes.addFlashAttribute("message",
                "File '" + file.getOriginalFilename() + "' has been successfully uploaded!");

        return "redirect:/upload-status";
    }

    /**
     * Display the upload status page.
     */
    @GetMapping("/upload-status")
    public String uploadStatus() {
        return "upload-status";
    }

    /**
     * Display the multiple file upload page.
     */
    @GetMapping("/upload-multiple")
    public String showMultipleUploadPage() {
        return "upload-multiple";
    }

    /**
     * Handle multiple file upload via AJAX.
     *
     * @param files Array of uploaded files
     * @return ResponseEntity with success/error message
     */
    @PostMapping("/upload/multiple")
    public ResponseEntity<?> uploadMultipleFiles(@RequestParam("files") MultipartFile[] files) {

        // Get file names and filter out empty ones
        String filesName = Arrays.stream(files)
                .map(MultipartFile::getOriginalFilename)
                .filter(name -> name != null && !name.isEmpty())
                .collect(Collectors.joining(", "));

        // Check if all files are empty
        if (filesName.isEmpty()) {
            return new ResponseEntity<>("Please upload files with data", HttpStatus.OK);
        }

        // Convert array to list for easier processing
        List<MultipartFile> filesList = Arrays.asList(files);

        // Create upload directory if it doesn't exist
        try {
            Path uploadPath = Paths.get(UPLOAD_FOLDER);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }

            // Process each file
            for (MultipartFile multipartFile : filesList) {
                if (!multipartFile.isEmpty()) {
                    byte[] bytes = multipartFile.getBytes();
                    Path path = Paths.get(UPLOAD_FOLDER + multipartFile.getOriginalFilename());
                    Files.write(path, bytes);
                }
            }
        } catch (IOException e) {
            return new ResponseEntity<>("Error uploading files: " + e.getMessage(),
                    HttpStatus.INTERNAL_SERVER_ERROR);
        }

        return new ResponseEntity<>("Successfully uploaded files: " + filesName, HttpStatus.OK);
    }
}
