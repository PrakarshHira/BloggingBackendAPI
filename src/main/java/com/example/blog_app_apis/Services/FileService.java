package com.example.blog_app_apis.Services;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class FileService {
    public String uploadFile(String path, MultipartFile file) throws IOException {
        //file name
        String originalFilename = file.getOriginalFilename();//image.png
        String uniqueId = UUID.randomUUID().toString();
        String uniqueName = uniqueId.concat(originalFilename.substring(originalFilename.lastIndexOf(".")));
        //full path
        String filePath = path + File.separator + uniqueName;//path/image.png
        //create folder if not created
        File fileobj=new File(path);
        if(!fileobj.exists()){
            fileobj.mkdirs();
        }
        //file copy
        Files.copy(file.getInputStream(), Paths.get(filePath));
        return originalFilename;

    }
    public InputStream getResource(String path, String fileName) throws IOException {
        String fullPath=path+File.separator+fileName;
        InputStream inputStream=new FileInputStream(fullPath);
        return inputStream;
    }

}
