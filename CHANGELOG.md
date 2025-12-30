# Changelog

All notable changes to the Spring Boot File Upload project will be documented in this file.

## [1.0.0] - 2024-12-29

### Added

- **Single File Upload**
  - Form-based file upload with Thymeleaf template
  - File validation for empty files
  - Redirect to status page with flash messages
  - Bootstrap-styled upload form

- **Multiple File Upload**
  - AJAX-based asynchronous file upload
  - jQuery FormData handling
  - Real-time result display without page reload
  - Loading indicator during upload
  - File selection preview

- **File Storage**
  - Configurable upload directory
  - Automatic directory creation
  - Original filename preservation
  - Byte array file writing

- **Exception Handling**
  - Global exception handler with `@ControllerAdvice`
  - `MultipartException` handling
  - `MaxUploadSizeExceededException` handling
  - User-friendly error messages

- **Tomcat Configuration**
  - Custom connector configuration
  - Prevention of connection reset on large files
  - `maxSwallowSize` set to unlimited

- **Configuration**
  - Configurable file size limits (10MB default)
  - Configurable request size limits (50MB default)
  - Thymeleaf cache disabled for development
  - DevTools integration for hot reload

- **UI/UX**
  - Bootstrap 5.3.2 styling
  - Gradient backgrounds
  - Responsive card layouts
  - Navigation between upload modes
  - Success/error visual feedback

- **Documentation**
  - Comprehensive README
  - Detailed USAGE guide
  - CLAUDE.md for AI assistants

### Dependencies

- Spring Boot 3.2.0
- Spring Boot Starter Web
- Spring Boot Starter Thymeleaf
- Spring Boot DevTools
- jQuery 3.7.1 (WebJar)
- Bootstrap 5.3.2 (WebJar)
- WebJars Locator Core

## Future Enhancements (Planned)

- [ ] Drag and drop file upload
- [ ] Upload progress bar
- [ ] File type validation/restrictions
- [ ] Image preview before upload
- [ ] File list management
- [ ] Delete uploaded files
- [ ] Database storage option
- [ ] Cloud storage integration (S3, Azure Blob)
- [ ] Virus scanning integration
- [ ] File compression option
