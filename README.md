# Spring Boot File Upload Application

A complete Spring Boot web application demonstrating single and multiple file upload functionality using Thymeleaf templates and AJAX-based uploads.

## Features

- **Single File Upload**: Traditional form-based file upload with page redirect
- **Multiple File Upload**: AJAX-based asynchronous upload without page reload
- **File Size Configuration**: Configurable maximum file size (default 10MB)
- **Exception Handling**: Graceful error handling for oversized files and upload errors
- **Tomcat Configuration**: Prevents connection reset on large file uploads
- **Bootstrap UI**: Modern, responsive user interface

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Thymeleaf Template Engine
- jQuery 3.7.1 (via WebJars)
- Bootstrap 5.3.2 (via WebJars)
- Maven

## Project Structure

```
Project_SpringBootFileUpload/
├── pom.xml
├── README.md
├── USAGE.md
├── CHANGELOG.md
├── CLAUDE.md
├── uploads/                    # Uploaded files storage
└── src/
    └── main/
        ├── java/
        │   └── com/example/fileupload/
        │       ├── FileUploadApplication.java
        │       ├── controller/
        │       │   └── FileUploadController.java
        │       ├── exception/
        │       │   └── FileUploadExceptionHandler.java
        │       └── config/
        │           └── TomcatConfig.java
        └── resources/
            ├── application.properties
            ├── templates/
            │   ├── upload.html
            │   ├── upload-status.html
            │   └── upload-multiple.html
            └── static/
                └── js/
                    └── main.js
```

## Quick Start

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

### Build and Run

```bash
# Clone or navigate to project directory
cd Project_SpringBootFileUpload

# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

### Access the Application

- **Single File Upload**: http://localhost:8080/upload
- **Multiple File Upload**: http://localhost:8080/upload-multiple

## Configuration

### File Size Limits

Edit `application.properties` to change file size limits:

```properties
# Maximum file size per file
spring.servlet.multipart.max-file-size=10MB

# Maximum request size (for multiple files)
spring.servlet.multipart.max-request-size=50MB
```

### Upload Directory

By default, files are uploaded to the `uploads/` folder in the project root. To change this, modify the `UPLOAD_FOLDER` constant in `FileUploadController.java`:

```java
private static final String UPLOAD_FOLDER = "your/custom/path/";
```

## API Endpoints

| Method | Endpoint           | Description                    |
|--------|-------------------|--------------------------------|
| GET    | `/`               | Redirect to upload page        |
| GET    | `/upload`         | Single file upload form        |
| POST   | `/upload`         | Handle single file upload      |
| GET    | `/upload-status`  | Display upload status          |
| GET    | `/upload-multiple`| Multiple file upload form      |
| POST   | `/upload/multiple`| Handle multiple files (AJAX)   |

## Key Concepts Demonstrated

### MultipartFile

Spring's `MultipartFile` interface represents an uploaded file. Key methods:
- `getOriginalFilename()` - Original filename
- `getBytes()` - File content as byte array
- `isEmpty()` - Check if file has content

### AJAX File Upload

The multiple file upload uses jQuery AJAX with:
- `FormData` object for file packaging
- `processData: false` to prevent data transformation
- `contentType: false` to let browser set multipart boundary

### Exception Handling

Uses `@ControllerAdvice` to globally handle:
- `MultipartException` - General upload errors
- `MaxUploadSizeExceededException` - File too large

### Tomcat Configuration

Custom configuration prevents connection reset when file exceeds limit, allowing proper error handling.

## Screenshots

### Single File Upload
![Single Upload](docs/single-upload.png)

### Multiple File Upload
![Multiple Upload](docs/multiple-upload.png)

## License

This project is for educational purposes as part of the Java Spring Boot Complete Course Bundle.

## Credits

Based on the Java Spring Boot Advanced course tutorials on file upload functionality.
