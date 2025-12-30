package com.example.fileupload.exception;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.multipart.MultipartException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * Global exception handler for file upload operations.
 *
 * Handles:
 * - MultipartException: General multipart file errors
 * - MaxUploadSizeExceededException: File size limit exceeded
 */
@ControllerAdvice
public class FileUploadExceptionHandler {

    /**
     * Handle general multipart exceptions.
     *
     * @param exception The multipart exception
     * @param redirectAttributes For flash messages
     * @return Redirect to upload status page with error message
     */
    @ExceptionHandler(MultipartException.class)
    public String handleMultipartException(MultipartException exception,
                                           RedirectAttributes redirectAttributes) {

        String message = exception.getCause() != null
                ? exception.getCause().getMessage()
                : exception.getMessage();

        redirectAttributes.addFlashAttribute("message", "Error: " + message);
        redirectAttributes.addFlashAttribute("error", true);

        return "redirect:/upload-status";
    }

    /**
     * Handle file size exceeded exceptions.
     *
     * @param exception The max upload size exceeded exception
     * @param redirectAttributes For flash messages
     * @return Redirect to upload status page with error message
     */
    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String handleMaxSizeException(MaxUploadSizeExceededException exception,
                                         RedirectAttributes redirectAttributes) {

        redirectAttributes.addFlashAttribute("message",
                "Error: File size exceeds the maximum permitted size! Maximum allowed: 10MB");
        redirectAttributes.addFlashAttribute("error", true);

        return "redirect:/upload-status";
    }
}
