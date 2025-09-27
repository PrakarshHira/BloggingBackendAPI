package com.example.blog_app_apis.Controllers;

import com.example.blog_app_apis.Config.AppConstant;
import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.ApiResponse;
import com.example.blog_app_apis.Payloads.PostDTO;
import com.example.blog_app_apis.Payloads.PostResponse;
import com.example.blog_app_apis.Services.FileService;
import com.example.blog_app_apis.Services.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StreamUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;

@RestController
@RequestMapping("api")
public class PostController {
    @Autowired
    private FileService fileService;
    @Autowired
    private PostService postService;
    @Value("${project.image}")
    private String path;
    @PostMapping("/user/{userId}/category/{categoryId}/")
    public ResponseEntity<PostDTO> createPost(@RequestBody PostDTO postDTO, @PathVariable  Integer userId, @PathVariable Integer categoryId) throws ResourcenotfoundException {
        PostDTO post = postService.createPost(postDTO, userId, categoryId);
        return new ResponseEntity<>(post, HttpStatus.CREATED);
    }
    @GetMapping("/posts/{postId}")
    public ResponseEntity<PostDTO> getPostById(@PathVariable Integer postId) throws ResourcenotfoundException {
        PostDTO postById = postService.getPostById(postId);
        return new ResponseEntity<>(postById, HttpStatus.OK);
    }
    @GetMapping("/category/{categoryId}/posts")
    public ResponseEntity<List<PostDTO>> getPostByCategory(@PathVariable Integer categoryId) throws ResourcenotfoundException {
        List<PostDTO> postByCategory = postService.getPostByCategory(categoryId);
        return new ResponseEntity<>(postByCategory,HttpStatus.OK);
    }
    @GetMapping("/user/{userId}/posts")
    public ResponseEntity<List<PostDTO>> getPostByUser(@PathVariable Integer userId) throws ResourcenotfoundException {
        List<PostDTO> postByUser = postService.getPostByUser(userId);
        return new ResponseEntity<>(postByUser,HttpStatus.OK);
    }
    @GetMapping("/posts")
    public ResponseEntity<PostResponse> getAllPosts(@RequestParam(value = "pageNumber", defaultValue = AppConstant.PAGE_NUMBER, required = false) Integer pageNumber,
                                                    @RequestParam(value = "pageSize", defaultValue = AppConstant.PAGE_SIZE, required = false) Integer pageSize,@RequestParam(value = "sortBy", defaultValue = AppConstant.SORT_BY, required = false) String sortby,@RequestParam(value = "sortDir", defaultValue = AppConstant.SORT_DIR, required = false) String sortDir) {
        PostResponse allPosts = postService.getAllPosts(pageNumber, pageSize, sortby,sortDir);
        return new ResponseEntity<>(allPosts,HttpStatus.OK);
    }
    @DeleteMapping("/posts/{postId}")
    public ApiResponse deletePost(@PathVariable Integer postId) throws ResourcenotfoundException {
        postService.deletePost(postId);
        return new ApiResponse("Post Deleted Successfully", true);
    }
    @PutMapping("/posts/{postId}")
    public ResponseEntity<PostDTO> updatePost(@RequestBody PostDTO postDTO, @PathVariable Integer postId) throws ResourcenotfoundException {
        PostDTO updatedPost = postService.updatePost(postDTO, postId);
        return new ResponseEntity<>(updatedPost,HttpStatus.OK);
    }
    @GetMapping("/posts/search/{keywords}")
    public ResponseEntity<List<PostDTO>> secahbyTitle(@PathVariable String keywords){
        List<PostDTO> postDTOS = postService.searchPosts(keywords);
        return new ResponseEntity<>(postDTOS,HttpStatus.OK);
    }
    @PostMapping("post/image/upload/{pid}")
    public ResponseEntity<PostDTO> uploadPostImage(@RequestParam MultipartFile image, @PathVariable Integer pid) throws ResourcenotfoundException, IOException {
        PostDTO postById = postService.getPostById(pid);
        String fileName = fileService.uploadFile(path, image);
        postById.setImageName(fileName);
        PostDTO postDTO = postService.updatePost(postById, pid);
        return new ResponseEntity<>(postDTO,HttpStatus.OK);
    }
    @GetMapping(value = "/post/image/{imageName}",produces = MediaType.IMAGE_PNG_VALUE)
    public void downloadImage(@PathVariable String imageName, HttpServletResponse response) throws IOException {
        InputStream resource = fileService.getResource(path, imageName);
        response.setContentType(MediaType.IMAGE_PNG_VALUE);
        StreamUtils.copy(resource, response.getOutputStream());
    }
}
