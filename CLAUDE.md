# CLAUDE.md - AI Assistant Instructions

This file provides guidance for AI assistants working on the Spring Boot File Upload project.

## Project Overview

This is a Spring Boot 3.2.0 web application demonstrating file upload functionality:
- Single file upload via traditional form submission
- Multiple file upload via AJAX/jQuery
- File storage management and exception handling

## Tech Stack

- **Backend**: Java 17, Spring Boot 3.2.0
- **Template Engine**: Thymeleaf
- **Frontend**: jQuery 3.7.1, Bootstrap 5.3.2 (via WebJars)
- **Build Tool**: Maven

## Project Structure

```
src/main/java/com/example/fileupload/
├── FileUploadApplication.java       # Main Spring Boot application
├── controller/
│   └── FileUploadController.java    # All HTTP endpoints
├── exception/
│   └── FileUploadExceptionHandler.java  # Global exception handling
└── config/
    └── TomcatConfig.java            # Tomcat connector customization

src/main/resources/
├── application.properties           # Spring Boot configuration
├── templates/
│   ├── upload.html                  # Single file upload page
│   ├── upload-status.html           # Status display page
│   └── upload-multiple.html         # Multiple file upload (AJAX)
└── static/js/
    └── main.js                      # jQuery AJAX upload logic
```

## Key Files and Their Purposes

### FileUploadController.java
- `GET /` → redirects to upload page
- `GET /upload` → displays single file upload form
- `POST /upload` → handles single file upload, returns redirect
- `GET /upload-status` → displays upload result
- `GET /upload-multiple` → displays AJAX upload form
- `POST /upload/multiple` → handles multiple files, returns ResponseEntity

### FileUploadExceptionHandler.java
- Handles `MultipartException` globally
- Handles `MaxUploadSizeExceededException`
- Redirects to status page with error messages

### TomcatConfig.java
- Prevents "connection reset" on oversized files
- Sets `maxSwallowSize` to -1 (unlimited)
- Allows Spring to handle exceptions properly

### main.js
- jQuery document ready handler
- Prevents default form submission
- Creates FormData from form
- Sends AJAX POST to `/upload/multiple`
- Updates result div with success/error

## Common Modifications

### Change Upload Directory
```java
// In FileUploadController.java
private static final String UPLOAD_FOLDER = "your/path/";
```

### Change File Size Limits
```properties
# In application.properties
spring.servlet.multipart.max-file-size=20MB
spring.servlet.multipart.max-request-size=100MB
```

### Add File Type Validation
```java
String contentType = file.getContentType();
if (!allowedTypes.contains(contentType)) {
    // Return error
}
```

## Build Commands

```bash
# Build
mvn clean install

# Run
mvn spring-boot:run

# Package as JAR
mvn package

# Run JAR
java -jar target/springboot-file-upload-1.0.0.jar
```

## Testing Endpoints

```bash
# Single file upload
curl -F "file=@test.txt" http://localhost:8080/upload

# Multiple file upload
curl -F "files=@file1.txt" -F "files=@file2.txt" http://localhost:8080/upload/multiple
```

## Important Notes

1. **Upload folder**: Created automatically if it doesn't exist
2. **File names**: Original filenames are preserved
3. **Empty files**: Rejected with error message
4. **Large files**: Handled gracefully via TomcatConfig
5. **DevTools**: Enabled for hot reload during development

## Extending the Project

### Add Database Storage
1. Add Spring Data JPA dependency
2. Create FileEntity with file metadata
3. Store file path or bytes in database
4. Add FileRepository interface

### Add Cloud Storage
1. Add AWS SDK or Azure Storage dependency
2. Create StorageService interface
3. Implement S3StorageService or AzureBlobService
4. Inject and use in controller

### Add File Download
```java
@GetMapping("/download/{filename}")
public ResponseEntity<Resource> downloadFile(@PathVariable String filename) {
    Path path = Paths.get(UPLOAD_FOLDER + filename);
    Resource resource = new UrlResource(path.toUri());
    return ResponseEntity.ok()
        .header(HttpHeaders.CONTENT_DISPOSITION,
            "attachment; filename=\"" + resource.getFilename() + "\"")
        .body(resource);
}
```
