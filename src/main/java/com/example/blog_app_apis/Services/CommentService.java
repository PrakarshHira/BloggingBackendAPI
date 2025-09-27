package com.example.blog_app_apis.Services;

import com.example.blog_app_apis.Entity.Comment;
import com.example.blog_app_apis.Entity.Post;
import com.example.blog_app_apis.Exceptions.ResourcenotfoundException;
import com.example.blog_app_apis.Payloads.CommentDTO;
import com.example.blog_app_apis.Payloads.PostDTO;
import com.example.blog_app_apis.Payloads.UserDTO;
import com.example.blog_app_apis.Repository.CommentRepo;
import com.example.blog_app_apis.Repository.PostRepo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CommentService {
    @Autowired
    private UserService userService;
    @Autowired
    private PostService postService;
    @Autowired
    private CommentRepo commentRepo;
    @Autowired
    private ModelMapper modelMapper;
    @Autowired
    private PostRepo postRepo;

    public CommentDTO craeteComments(CommentDTO commentDTO, Integer postId) throws ResourcenotfoundException {
        //UserDTO userById = userService.getUserById(userId);
        Comment comment = modelMapper.map(commentDTO, Comment.class);
        Post post = postRepo.findById(postId).orElseThrow(() -> new ResourcenotfoundException("Post", "Post id", postId));
        //comment.setUser(modelMapper.map(userById, com.example.blog_app_apis.Entity.User.class));
        comment.setPost(post);
        Comment save = commentRepo.save(comment);
        return modelMapper.map(save, CommentDTO.class);
    }
    public void deleteComments(Integer cid) throws ResourcenotfoundException {
        Comment comment = commentRepo.findById(cid).orElseThrow(() -> new ResourcenotfoundException("Comment", "Comment id", cid));
        commentRepo.delete(comment);

    }


}
