package com.example.blog_app_apis.Controllers;

import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.ApiResponse;
import com.example.blog_app_apis.Payloads.CommentDTO;
import com.example.blog_app_apis.Services.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/comments")
public class CommentController {
    @Autowired
    private CommentService commentService;
    @PostMapping("post/{postId}/comments")
    public CommentDTO createComment(@RequestBody CommentDTO commentDTO, @PathVariable Integer postId) throws ResourcenotfoundException {
        CommentDTO commentDTO1 = commentService.craeteComments(commentDTO, postId);
        return commentDTO1;
    }
    @DeleteMapping("/{cid}")
    public ResponseEntity<ApiResponse> deleteComment(@PathVariable Integer cid) throws ResourcenotfoundException {
        commentService.deleteComments(cid);
        return new ResponseEntity<>(new ApiResponse("Comment Deleted Successfully", true), org.springframework.http.HttpStatus.OK);
    }
}
