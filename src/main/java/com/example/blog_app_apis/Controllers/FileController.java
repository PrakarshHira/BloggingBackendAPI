package com.example.blog_app_apis.Controllers;

import com.example.blog_app_apis.Payloads.FileResponse;
import com.example.blog_app_apis.Services.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;

@RestController
@RequestMapping("/api/files")
public class FileController {
    @Value("${project.image}")
    private String path;
    @Autowired
    private FileService fileService;
    @PostMapping("/upload")
    public ResponseEntity<FileResponse> uploadFile(@RequestParam("image") MultipartFile image) {
        try {
            fileService.uploadFile(path, image);
            return new ResponseEntity<FileResponse>(new FileResponse(image.getOriginalFilename(), "file uploaded successfully",true), org.springframework.http.HttpStatus.OK);

        } catch (IOException e) {
            throw new RuntimeException("imge not uploaded!!");
        }

    }
    @GetMapping("/download/{imageName}")
    public void downloadFile(@PathVariable String imageName, HttpServletResponse response){
        try {
            InputStream resource = fileService.getResource(path, imageName);
            response.setContentType(MediaType.IMAGE_JPEG_VALUE);
            int copy = StreamUtils.copy(resource, response.getOutputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
