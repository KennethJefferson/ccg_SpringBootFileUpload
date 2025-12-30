# Usage Guide - Spring Boot File Upload

This guide provides detailed instructions for using the Spring Boot File Upload application.

## Table of Contents

1. [Getting Started](#getting-started)
2. [Single File Upload](#single-file-upload)
3. [Multiple File Upload](#multiple-file-upload)
4. [Error Handling](#error-handling)
5. [Customization](#customization)
6. [Troubleshooting](#troubleshooting)

## Getting Started

### Starting the Application

```bash
# Using Maven
mvn spring-boot:run

# Or using the JAR file
java -jar target/springboot-file-upload-1.0.0.jar
```

The application starts on port 8080 by default.

### Accessing the Application

Open your browser and navigate to:
- http://localhost:8080 (redirects to upload page)
- http://localhost:8080/upload (single file upload)
- http://localhost:8080/upload-multiple (multiple file upload)

## Single File Upload

### Step-by-Step

1. Navigate to http://localhost:8080/upload
2. Click "Choose File" or drag a file onto the file input
3. Select a file (max 10MB by default)
4. Click "Upload File"
5. View the success/error message on the status page

### Form Details

The single file upload uses a standard HTML form with:
- `method="POST"`
- `enctype="multipart/form-data"`
- File input with `name="file"`

### Controller Handling

```java
@PostMapping("/upload")
public String uploadFile(@RequestParam("file") MultipartFile file,
                         RedirectAttributes redirectAttributes) {
    // File processing logic
}
```

## Multiple File Upload

### Step-by-Step

1. Navigate to http://localhost:8080/upload-multiple
2. Click "Choose Files" (hold Ctrl/Cmd to select multiple)
3. Select multiple files
4. Click "Upload Files"
5. View the result in the same page (no redirect)

### AJAX Implementation

The multiple upload uses jQuery AJAX:

```javascript
$.ajax({
    type: 'POST',
    enctype: 'multipart/form-data',
    url: '/upload/multiple',
    data: formData,
    processData: false,
    contentType: false,
    success: function(data) {
        // Handle success
    },
    error: function(xhr, status, error) {
        // Handle error
    }
});
```

### Benefits of AJAX Upload

- **No page reload**: User stays on the same page
- **Real-time feedback**: Immediate success/error display
- **Better UX**: Loading indicator during upload
- **Multiple files**: Handle batch uploads efficiently

## Error Handling

### Empty File

If you upload an empty file:
- Single upload: Redirects to status page with "Please upload a file with data"
- Multiple upload: Shows message in result box

### File Too Large

When file exceeds the maximum size:
1. Tomcat configuration prevents connection reset
2. Exception handler catches `MaxUploadSizeExceededException`
3. User sees friendly error message

### Changing Size Limits

```properties
# In application.properties
spring.servlet.multipart.max-file-size=20MB
spring.servlet.multipart.max-request-size=100MB
```

## Customization

### Change Upload Directory

Edit `FileUploadController.java`:

```java
// Change from relative path
private static final String UPLOAD_FOLDER = "uploads/";

// To absolute path
private static final String UPLOAD_FOLDER = "C:/uploaded-files/";

// Or use user home
private static final String UPLOAD_FOLDER = System.getProperty("user.home") + "/uploads/";
```

### Change Port

```properties
# In application.properties
server.port=9090
```

### Add File Type Restrictions

```java
@PostMapping("/upload")
public String uploadFile(@RequestParam("file") MultipartFile file,
                         RedirectAttributes redirectAttributes) {

    // Validate file type
    String contentType = file.getContentType();
    if (!contentType.equals("application/pdf") &&
        !contentType.startsWith("image/")) {
        redirectAttributes.addFlashAttribute("message",
            "Only PDF and image files are allowed!");
        redirectAttributes.addFlashAttribute("error", true);
        return "redirect:/upload-status";
    }

    // Continue with upload...
}
```

### Add Progress Bar (Multiple Upload)

Modify `main.js`:

```javascript
$.ajax({
    // ... existing config ...
    xhr: function() {
        var xhr = new window.XMLHttpRequest();
        xhr.upload.addEventListener('progress', function(e) {
            if (e.lengthComputable) {
                var percent = Math.round((e.loaded / e.total) * 100);
                $('#progressBar').css('width', percent + '%');
                $('#progressBar').text(percent + '%');
            }
        });
        return xhr;
    }
});
```

## Troubleshooting

### Connection Reset Error

**Problem**: Browser shows "Connection reset" when uploading large files.

**Solution**: Ensure `TomcatConfig.java` is present with:
```java
protocol.setMaxSwallowSize(-1);
```

### Files Not Saving

**Problem**: Upload succeeds but files don't appear in folder.

**Solutions**:
1. Check the upload directory path
2. Ensure the application has write permissions
3. Verify the directory exists (it's created automatically)

### AJAX Not Working

**Problem**: Multiple upload page doesn't respond to submit.

**Solutions**:
1. Check browser console for JavaScript errors
2. Verify jQuery is loading correctly
3. Check network tab for failed requests

### Thymeleaf Template Errors

**Problem**: HTML parsing errors on startup.

**Solutions**:
1. Ensure all tags are properly closed
2. Use `<br/>` instead of `<br>`
3. Use `<input/>` instead of `<input>`

### 404 Not Found

**Problem**: Pages not loading.

**Solutions**:
1. Verify application is running (`mvn spring-boot:run`)
2. Check port in application.properties
3. Ensure templates are in `src/main/resources/templates/`

## Testing

### Manual Testing

1. **Test empty file upload**:
   - Create an empty file and upload it
   - Verify error message appears

2. **Test large file upload**:
   - Try uploading a file > 10MB
   - Verify size exceeded error appears

3. **Test multiple files**:
   - Select 3+ files and upload
   - Verify all files are saved

### Automated Testing

```java
@SpringBootTest
@AutoConfigureMockMvc
class FileUploadControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testFileUpload() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
            "file", "test.txt", "text/plain", "Hello World".getBytes()
        );

        mockMvc.perform(multipart("/upload").file(file))
               .andExpect(status().is3xxRedirection())
               .andExpect(flash().attribute("message",
                   containsString("successfully")));
    }
}
```
