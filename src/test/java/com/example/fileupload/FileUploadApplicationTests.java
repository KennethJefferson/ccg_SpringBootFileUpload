package com.example.fileupload;

import com.example.fileupload.controller.FileUploadController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.test.web.servlet.MockMvc;

import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Integration tests for the File Upload application.
 */
@SpringBootTest
@AutoConfigureMockMvc
class FileUploadApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private FileUploadController controller;

    @Test
    void contextLoads() {
        assertThat(controller).isNotNull();
    }

    @Test
    void testUploadPageLoads() throws Exception {
        mockMvc.perform(get("/upload"))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Single File Upload")));
    }

    @Test
    void testMultipleUploadPageLoads() throws Exception {
        mockMvc.perform(get("/upload-multiple"))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Multiple File Upload")));
    }

    @Test
    void testUploadStatusPageLoads() throws Exception {
        mockMvc.perform(get("/upload-status"))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Upload Status")));
    }

    @Test
    void testSingleFileUpload() throws Exception {
        MockMultipartFile file = new MockMultipartFile(
            "file",
            "test-file.txt",
            "text/plain",
            "Hello, World!".getBytes()
        );

        mockMvc.perform(multipart("/upload").file(file))
               .andExpect(status().is3xxRedirection())
               .andExpect(redirectedUrl("/upload-status"))
               .andExpect(flash().attribute("message",
                   containsString("successfully")));
    }

    @Test
    void testEmptyFileUpload() throws Exception {
        MockMultipartFile emptyFile = new MockMultipartFile(
            "file",
            "empty.txt",
            "text/plain",
            new byte[0]
        );

        mockMvc.perform(multipart("/upload").file(emptyFile))
               .andExpect(status().is3xxRedirection())
               .andExpect(redirectedUrl("/upload-status"))
               .andExpect(flash().attribute("message",
                   containsString("Please upload a file with data")));
    }

    @Test
    void testMultipleFileUpload() throws Exception {
        MockMultipartFile file1 = new MockMultipartFile(
            "files",
            "file1.txt",
            "text/plain",
            "Content 1".getBytes()
        );

        MockMultipartFile file2 = new MockMultipartFile(
            "files",
            "file2.txt",
            "text/plain",
            "Content 2".getBytes()
        );

        mockMvc.perform(multipart("/upload/multiple")
                .file(file1)
                .file(file2))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Successfully uploaded")));
    }

    @Test
    void testMultipleEmptyFilesUpload() throws Exception {
        MockMultipartFile emptyFile = new MockMultipartFile(
            "files",
            "",
            "text/plain",
            new byte[0]
        );

        mockMvc.perform(multipart("/upload/multiple").file(emptyFile))
               .andExpect(status().isOk())
               .andExpect(content().string(containsString("Please upload files with data")));
    }

    @Test
    void testRootRedirect() throws Exception {
        mockMvc.perform(get("/"))
               .andExpect(status().isOk());
    }
}
